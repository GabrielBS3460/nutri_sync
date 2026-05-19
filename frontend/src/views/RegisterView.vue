<template>
  <div class="flex items-center justify-center min-h-screen bg-gym-dark p-4">
    <div class="w-full max-w-md p-10 bg-gym-card border border-gray-800 shadow-2xl relative overflow-hidden">
      <!-- Decorativo -->
      <div class="absolute -bottom-10 -left-10 w-32 h-32 bg-gym-red opacity-10 blur-3xl"></div>
      
      <div class="relative z-10 text-center mb-10">
        <h1 class="text-4xl font-black text-white tracking-tighter uppercase italic">
          Nutri<span class="text-gym-red">Sync</span>
        </h1>
        <p class="text-gray-500 text-xs font-bold uppercase tracking-widest mt-2">Comece sua Jornada</p>
      </div>

      <form @submit.prevent="handleRegister" class="space-y-4">
        <div class="space-y-1">
          <label class="block text-[10px] font-bold uppercase tracking-widest text-gray-500">Usuário</label>
          <input v-model="form.username" type="text" 
            class="w-full bg-black border border-gray-800 p-4 text-white focus:border-gym-red outline-none transition-colors" 
            placeholder="Escolha um username" required />
        </div>
        <div class="space-y-1">
          <label class="block text-[10px] font-bold uppercase tracking-widest text-gray-500">Email</label>
          <input v-model="form.email" type="email" 
            class="w-full bg-black border border-gray-800 p-4 text-white focus:border-gym-red outline-none transition-colors" 
            placeholder="seu@email.com" required />
        </div>
        <div class="space-y-1">
          <label class="block text-[10px] font-bold uppercase tracking-widest text-gray-500">Senha</label>
          <input v-model="form.password" type="password" 
            class="w-full bg-black border border-gray-800 p-4 text-white focus:border-gym-red outline-none transition-colors" 
            placeholder="Crie uma senha forte" required />
        </div>
        
        <button type="submit" :disabled="authStore.loading" 
          class="w-full py-5 mt-4 bg-gym-red text-white font-black uppercase italic tracking-widest hover:bg-red-700 transition-all shadow-lg shadow-red-900/20 disabled:opacity-50">
          {{ authStore.loading ? 'Criando Conta...' : 'Finalizar Registro' }}
        </button>
      </form>

      <p class="mt-8 text-center text-xs font-bold uppercase tracking-widest text-gray-600">
        Já faz parte do time? 
        <router-link to="/login" class="text-gym-red hover:text-white transition-colors underline decoration-2 underline-offset-4">
          Faça Login
        </router-link>
      </p>
    </div>
  </div>
</template>

<script setup lang="ts">
import { reactive } from 'vue';
import { useAuthStore } from '../stores/auth';
import { useRouter } from 'vue-router';

const authStore = useAuthStore();
const router = useRouter();
const form = reactive({ username: '', email: '', password: '' });

const handleRegister = async () => {
  try {
    await authStore.register(form);
    router.push('/');
  } catch (err) {
    alert(authStore.error);
  }
};
</script>
