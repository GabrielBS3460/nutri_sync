# NutriSync | AI Performance Platform 🚀

O NutriSync é uma plataforma inteligente de nutrição desenvolvida para servir como uma ferramenta de uso intuitivo para geração de uma dieta baseada na sua rotina.

---

## 💡 O que é o NutriSync?

O NutriSync é um "Coach Digital" que utiliza a API do **Google Gemini (IA)** para analisar seu perfil biológico (idade, peso, altura, gênero), seu nível de atividade e seus treinos atuais. Com base nisso, ele sincroniza e gera um plano alimentar completo com:

- **4 Refeições Diárias:** Café da Manhã, Almoço, Café da Tarde e Jantar.
- **3 Opções por Refeição:** Variedade para você não enjoar da dieta.
- **Cálculo de Macros:** Divisão precisa de Proteínas, Carboidratos e Gorduras para cada opção.

---

## 🛠️ Tecnologias Utilizadas

O projeto utiliza o que há de mais moderno no desenvolvimento de software fullstack:

### Backend
- **Java 21 & Spring Boot 3:** Estabilidade e performance para a API.
- **Spring Security + JWT:** Autenticação segura para proteger seus dados.
- **Spring Data JPA & PostgreSQL:** Persistência de dados robusta.
- **Liquibase:** Controle de versão do banco de dados.
- **Google Gemini API:** O motor de IA que gera as dietas personalizadas.
- **Docker:** Para rodar o banco de dados de forma isolada e rápida.

### Frontend
- **Vue.js 3 (Composition API):** Interface reativa e moderna.
- **Tailwind CSS:** Design "Dark Mode" de alto impacto.
- **TypeScript:** Segurança e tipagem no código do cliente.
- **Vite:** Ferramenta de build ultra-rápida.
- **Pinia:** Gerenciamento de estado global.

---

## 🚀 Como Rodar o Projeto

### Pré-requisitos
- Docker instalado.
- Java 21 ou superior.
- Node.js (v18 ou superior).
- Uma chave de API do Google Gemini (gratuita).

### Passo 1: O Banco de Dados
Na raiz do projeto, suba o container do PostgreSQL:
```bash
docker-compose up -d
```

### Passo 2: O Backend
Configure sua chave da IA no arquivo `src/main/resources/application.properties` ou como variável de ambiente `AI_API_KEY`. Depois, rode:
```bash
mvn spring-boot:run
```

### Passo 3: O Frontend
Entre na pasta `frontend`, instale as dependências e inicie o servidor de desenvolvimento:
```bash
cd frontend
npm install
npm run dev
```

---
