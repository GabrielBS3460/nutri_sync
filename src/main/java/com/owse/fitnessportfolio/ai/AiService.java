package com.owse.fitnessportfolio.ai;

import com.owse.fitnessportfolio.diet.DietPlan;
import com.owse.fitnessportfolio.diet.DietPlanRepository;
import com.owse.fitnessportfolio.profile.Profile;
import com.owse.fitnessportfolio.user.User;
import com.owse.fitnessportfolio.workout.Workout;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class AiService {

    private final DietPlanRepository dietPlanRepository;
    
    @Value("${application.ai.api-key}")
    private String apiKey;

    private final RestClient restClient = RestClient.builder()
            .baseUrl("https://generativelanguage.googleapis.com/v1beta/models/gemini-2.5-flash:generateContent")
            .build();

    public DietAiResponse generateDietPlan(User user, Profile profile, List<Workout> workouts) {
        String systemPrompt = String.format("""
            Você é um nutricionista esportivo de elite.
            Seu objetivo atual para este paciente é: %s.
            Calcule a TMB e macros com base nos dados do usuário e ajuste as calorias para o objetivo específico.
            Forneça um plano de dieta com EXATAMENTE 4 refeições (Café da Manhã, Almoço, Café da Tarde e Jantar).
            Cada refeição deve ter EXATAMENTE 3 opções de cardápio.
            A saída DEVE ser um JSON estrito (sem markdown, apenas o objeto) seguindo este formato:
            {
              "totalCalories": 2500,
              "proteinG": 180,
              "carbsG": 300,
              "fatsG": 70,
              "meals": [
                {
                  "mealName": "Café da Manhã",
                  "options": [
                    {"description": "Opção 1...", "calories": 500, "protein": 30, "carbs": 60, "fats": 15},
                    {"description": "Opção 2...", "calories": 500, "protein": 32, "carbs": 58, "fats": 16},
                    {"description": "Opção 3...", "calories": 500, "protein": 28, "carbs": 62, "fats": 14}
                  ]
                }
              ]
            }
            """, profile.getGoal());

        String userPrompt = String.format(
            "Dados do Usuário: Idade %d, Peso %.2fkg, Altura %.2fcm, Gênero %s, Atividade %s, Objetivo %s. " +
            "Treinos: %s",
            profile.getAge(), profile.getWeight(), profile.getHeight(), profile.getGender(),
            profile.getActivityLevel(), profile.getGoal(),
            workouts.stream().map(w -> w.getType() + " " + w.getFrequencyWeek() + "x/semana").collect(Collectors.joining(", "))
        );
        
        DietAiResponse response = callLlm(systemPrompt, userPrompt);
        saveDietPlan(user, response);
        return response;
    }

    private DietAiResponse callLlm(String system, String user) {
        String fullPrompt = system + "\n\nSolicitação do usuário:\n" + user;

        var requestBody = java.util.Map.of(
            "contents", List.of(
                java.util.Map.of("parts", List.of(
                    java.util.Map.of("text", fullPrompt)
                ))
            )
        );

        var result = restClient.post()
                .uri(uriBuilder -> uriBuilder.queryParam("key", apiKey).build())
                .body(requestBody)
                .retrieve()
                .body(java.util.Map.class);

        if (result == null || !result.containsKey("candidates")) {
            throw new RuntimeException("Erro ao chamar API do Gemini");
        }

        var candidates = (List<java.util.Map<String, Object>>) result.get("candidates");
        var content = (java.util.Map<String, Object>) candidates.get(0).get("content");
        var parts = (List<java.util.Map<String, String>>) content.get("parts");
        String jsonResponse = parts.get(0).get("text").replace("```json", "").replace("```", "").trim();

        try {
            return new com.fasterxml.jackson.databind.ObjectMapper().readValue(jsonResponse, DietAiResponse.class);
        } catch (Exception e) {
            throw new RuntimeException("Falha ao converter resposta da IA para JSON", e);
        }
    }

    private void saveDietPlan(User user, DietAiResponse response) {
        var dietPlan = DietPlan.builder()
                .user(user)
                .totalCalories(response.totalCalories())
                .proteinG(response.proteinG())
                .carbsG(response.carbsG())
                .fatsG(response.fatsG())
                .createdAt(LocalDateTime.now())
                .build();
        dietPlanRepository.save(dietPlan);
    }
}
