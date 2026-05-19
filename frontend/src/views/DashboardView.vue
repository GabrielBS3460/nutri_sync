<template>
  <div class="min-h-screen p-4 md:p-8 bg-gym-dark">
    <header class="flex justify-between items-center mb-12 border-b border-gray-800 pb-6">
      <div>
        <h1 class="text-4xl font-black text-white tracking-tighter uppercase italic">
          Nutri<span class="text-gym-red">Sync</span>
        </h1>
        <p class="text-gray-500 text-sm font-medium">Performance & Nutrition Dashboard</p>
      </div>
      <button @click="handleLogout" class="px-6 py-2 text-xs font-bold uppercase tracking-widest border border-gray-700 text-gray-400 rounded-none hover:bg-white hover:text-black transition-all">
        Logout
      </button>
    </header>

    <div class="grid grid-cols-1 lg:grid-cols-12 gap-8">
      <!-- Seção de Perfil -->
      <section class="lg:col-span-5 p-8 bg-gym-card border border-gray-800 rounded-none shadow-2xl">
        <div class="flex items-center mb-8">
          <div class="w-1 h-8 bg-gym-red mr-3"></div>
          <h2 class="text-2xl font-black uppercase italic text-white">Seu Perfil</h2>
        </div>
        
        <form @submit.prevent="saveProfile" class="space-y-6">
          <div class="grid grid-cols-2 gap-6">
            <div class="space-y-2">
              <label class="block text-[10px] font-bold uppercase tracking-widest text-gray-500">Idade</label>
              <input v-model="profile.age" type="number" class="w-full bg-black border border-gray-800 p-3 text-white focus:border-gym-red outline-none transition-colors" />
            </div>
            <div class="space-y-2">
              <label class="block text-[10px] font-bold uppercase tracking-widest text-gray-500">Gênero</label>
              <select v-model="profile.gender" class="w-full bg-black border border-gray-800 p-3 text-white focus:border-gym-red outline-none transition-colors">
                <option value="MASCULINO">Masculino</option>
                <option value="FEMININO">Feminino</option>
              </select>
            </div>
          </div>

          <div class="grid grid-cols-2 gap-6">
            <div class="space-y-2">
              <label class="block text-[10px] font-bold uppercase tracking-widest text-gray-500">Peso (kg)</label>
              <input v-model="profile.weight" type="number" step="0.1" class="w-full bg-black border border-gray-800 p-3 text-white focus:border-gym-red outline-none transition-colors" />
            </div>
            <div class="space-y-2">
              <label class="block text-[10px] font-bold uppercase tracking-widest text-gray-500">Altura (cm)</label>
              <input v-model="profile.height" type="number" class="w-full bg-black border border-gray-800 p-3 text-white focus:border-gym-red outline-none transition-colors" />
            </div>
          </div>

          <div class="space-y-6 pt-4 border-t border-gray-800">
            <div class="space-y-2">
              <label class="block text-[10px] font-bold uppercase tracking-widest text-gray-500">Nível de Atividade</label>
              <select v-model="profile.activityLevel" class="w-full bg-black border border-gray-800 p-3 text-white focus:border-gym-red outline-none transition-colors">
                <option value="SEDENTARIO">Sedentário (pouco ou nenhum exercício)</option>
                <option value="LEVE">Leve (exercício 1-3 dias/semana)</option>
                <option value="MODERADO">Moderado (exercício 3-5 dias/semana)</option>
                <option value="INTENSO">Intenso (exercício 6-7 dias/semana)</option>
                <option value="ATLETA">Atleta (treino pesado 2x ao dia)</option>
              </select>
            </div>
            <div class="space-y-2">
              <label class="block text-[10px] font-bold uppercase tracking-widest text-gray-500">Objetivo</label>
              <select v-model="profile.goal" class="w-full bg-black border border-gray-800 p-3 text-white focus:border-gym-red outline-none transition-colors">
                <option value="PERDA_PESO">Perda de Peso (Cutting)</option>
                <option value="MANUTENCAO">Manutenção (Bulk limpo)</option>
                <option value="GANHO_MASSA">Ganho de Massa (Bulking)</option>
              </select>
            </div>
          </div>

          <button type="submit" class="w-full py-4 bg-gym-red text-white font-black uppercase italic tracking-widest hover:bg-red-700 transition-all shadow-lg shadow-red-900/20">
            Atualizar Perfil
          </button>
        </form>
      </section>

      <!-- Seção de IA -->
      <section class="lg:col-span-7 flex flex-col justify-between">
        <div class="p-8 bg-gym-card border border-gray-800 relative overflow-hidden group">
          <div class="absolute top-0 right-0 w-32 h-32 bg-gym-red opacity-5 blur-3xl group-hover:opacity-20 transition-opacity"></div>
          
          <div class="relative z-10">
            <div class="flex items-center mb-6">
              <div class="w-1 h-8 bg-gym-red mr-3"></div>
              <h2 class="text-2xl font-black uppercase italic text-white">IA Coach</h2>
            </div>
            <p class="text-gray-400 mb-8 leading-relaxed max-w-md">
              Nossa inteligência artificial processará seus dados biométricos e objetivos para gerar uma estratégia nutricional de alta performance.
            </p>
            <button @click="generateDiet" :disabled="loadingAi" 
              class="w-full py-8 border-2 border-gym-red text-gym-red font-black uppercase italic text-xl tracking-tighter hover:bg-gym-red hover:text-white disabled:opacity-50 disabled:hover:bg-transparent disabled:hover:text-gym-red transition-all">
              {{ loadingAi ? 'Calculando macros...' : 'Gerar Plano Nutricional' }}
            </button>
          </div>
        </div>

        <!-- Ilustração ou Frase Motivacional -->
        <div class="mt-8 p-8 border border-gray-800 opacity-50 italic text-gray-500 text-sm">
          "Disciplina é a ponte entre metas e realizações."
        </div>
      </section>
    </div>

    <!-- Exibição da Dieta -->
    <div v-if="dietPlan" class="mt-12 bg-black border border-gym-red/30 p-8 md:p-12 shadow-2xl">
      <div class="flex flex-col md:flex-row justify-between items-start md:items-center mb-12 gap-6">
        <div>
          <h2 class="text-4xl font-black uppercase italic text-white tracking-tighter">Plano <span class="text-gym-red">Gerado</span></h2>
          <p class="text-gray-500 font-medium">Meta diária baseada no seu perfil</p>
        </div>
        <div class="grid grid-cols-2 md:grid-cols-4 gap-2 w-full md:w-auto">
          <div class="px-6 py-4 bg-gym-card border border-gray-800 text-center">
            <span class="block text-2xl font-black text-white">{{ dietPlan.totalCalories }}</span>
            <span class="text-[10px] text-gray-500 uppercase tracking-widest font-bold">Kcal</span>
          </div>
          <div class="px-6 py-4 bg-gym-card border border-gray-800 text-center">
            <span class="block text-2xl font-black text-gym-red">{{ dietPlan.proteinG }}g</span>
            <span class="text-[10px] text-gray-500 uppercase tracking-widest font-bold">Prot</span>
          </div>
          <div class="px-6 py-4 bg-gym-card border border-gray-800 text-center">
            <span class="block text-2xl font-black text-white">{{ dietPlan.carbsG }}g</span>
            <span class="text-[10px] text-gray-500 uppercase tracking-widest font-bold">Carb</span>
          </div>
          <div class="px-6 py-4 bg-gym-card border border-gray-800 text-center">
            <span class="block text-2xl font-black text-white">{{ dietPlan.fatsG }}g</span>
            <span class="text-[10px] text-gray-500 uppercase tracking-widest font-bold">Fat</span>
          </div>
        </div>
      </div>

      <div class="space-y-12">
        <div v-for="meal in dietPlan.meals" :key="meal.mealName" class="relative">
          <div class="flex items-center mb-6">
            <h3 class="text-xl font-black uppercase italic text-white bg-gym-red px-4 py-1 skew-x-[-10deg]">
              {{ meal.mealName }}
            </h3>
          </div>
          
          <div class="grid grid-cols-1 md:grid-cols-3 gap-6">
            <div v-for="(opt, idx) in meal.options" :key="idx" 
              class="group p-6 bg-gym-card border border-gray-800 hover:border-gym-red transition-all duration-300 relative">
              <span class="absolute top-4 right-6 text-4xl font-black text-gray-900 group-hover:text-gym-red/20 transition-colors">0{{ idx + 1 }}</span>
              <p class="text-gray-300 leading-relaxed mb-6 relative z-10 font-medium h-20 overflow-y-auto">
                {{ opt.description }}
              </p>
              <div class="grid grid-cols-2 gap-3 border-t border-gray-800 pt-4 mt-auto">
                <div class="bg-black/40 p-2 border border-gray-800 flex flex-col items-center">
                  <span class="text-[9px] text-gray-500 font-black uppercase tracking-tighter">Proteína</span>
                  <span class="text-sm font-black text-gym-red">{{ opt.protein }}g</span>
                </div>
                <div class="bg-black/40 p-2 border border-gray-800 flex flex-col items-center">
                  <span class="text-[9px] text-gray-500 font-black uppercase tracking-tighter">Carbos</span>
                  <span class="text-sm font-black text-white">{{ opt.carbs }}g</span>
                </div>
                <div class="bg-black/40 p-2 border border-gray-800 flex flex-col items-center">
                  <span class="text-[9px] text-gray-500 font-black uppercase tracking-tighter">Gordura</span>
                  <span class="text-sm font-black text-white">{{ opt.fats }}g</span>
                </div>
                <div class="bg-black/40 p-2 border border-gray-800 flex flex-col items-center">
                  <span class="text-[9px] text-gray-500 font-black uppercase tracking-tighter">Kcal</span>
                  <span class="text-sm font-black text-white">{{ opt.calories }}</span>
                </div>
              </div>
            </div>
          </div>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup lang="ts">
import { ref, onMounted } from 'vue';
import { useAuthStore } from '../stores/auth';
import { useRouter } from 'vue-router';
import api from '../services/api';
import type { Profile, DietPlan } from '../types';

const authStore = useAuthStore();
const router = useRouter();

const profile = ref<Profile>({ age: null, gender: 'MASCULINO', weight: null, height: null, activityLevel: 'MODERADO', goal: 'HIPERTROFIA' });
const loadingAi = ref(false);
const dietPlan = ref<DietPlan | null>(null);

onMounted(async () => {
  try {
    const res = await api.get<Profile>('/profile');
    profile.value = res.data;
  } catch (err) {
    console.log('Perfil novo ou não preenchido');
  }
});

const saveProfile = async () => {
  try {
    await api.post('/profile', profile.value);
    alert('Perfil atualizado!');
  } catch (err) {
    alert('Erro ao salvar perfil');
  }
};

const generateDiet = async () => {
  loadingAi.value = true;
  try {
    const res = await api.post<DietPlan>('/diet/generate');
    dietPlan.value = res.data;
  } catch (err) {
    alert('Configure sua API Key no backend primeiro!');
  } finally {
    loadingAi.value = false;
  }
};

const handleLogout = () => {
  authStore.logout();
  router.push('/login');
};
</script>
