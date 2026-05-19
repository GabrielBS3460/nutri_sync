import { defineStore } from 'pinia';
import api from '../services/api';

export const useAuthStore = defineStore('auth', {
  state: () => ({
    user: null,
    token: localStorage.getItem('token') || null,
    loading: false,
    error: null
  }),
  
  getters: {
    isAuthenticated: (state) => !!state.token
  },
  
  actions: {
    async login(credentials) {
      this.loading = true;
      try {
        const response = await api.post('/auth/login', credentials);
        this.token = response.data.token;
        localStorage.setItem('token', this.token);
        this.error = null;
      } catch (err) {
        this.error = err.response?.data?.message || 'Erro ao fazer login';
        throw err;
      } finally {
        this.loading = false;
      }
    },
    
    async register(userData) {
      this.loading = true;
      try {
        const response = await api.post('/auth/register', userData);
        this.token = response.data.token;
        localStorage.setItem('token', this.token);
        this.error = null;
      } catch (err) {
        this.error = err.response?.data?.message || 'Erro ao registrar';
        throw err;
      } finally {
        this.loading = false;
      }
    },
    
    logout() {
      this.token = null;
      this.user = null;
      localStorage.removeItem('token');
    }
  }
});
