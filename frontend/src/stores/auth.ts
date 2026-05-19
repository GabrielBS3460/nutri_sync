import { defineStore } from 'pinia';
import api from '../services/api';
import type { AuthResponse } from '../types';

interface AuthState {
  token: string | null;
  loading: boolean;
  error: string | null;
}

export const useAuthStore = defineStore('auth', {
  state: (): AuthState => ({
    token: localStorage.getItem('token') || null,
    loading: false,
    error: null
  }),
  
  getters: {
    isAuthenticated: (state) => !!state.token
  },
  
  actions: {
    async login(credentials: any) {
      this.loading = true;
      try {
        const response = await api.post<AuthResponse>('/auth/login', credentials);
        this.token = response.data.token;
        localStorage.setItem('token', this.token);
        this.error = null;
      } catch (err: any) {
        this.error = err.response?.data?.message || 'Erro ao fazer login';
        throw err;
      } finally {
        this.loading = false;
      }
    },
    
    async register(userData: any) {
      this.loading = true;
      try {
        const response = await api.post<AuthResponse>('/auth/register', userData);
        this.token = response.data.token;
        localStorage.setItem('token', this.token);
        this.error = null;
      } catch (err: any) {
        this.error = err.response?.data?.message || 'Erro ao registrar';
        throw err;
      } finally {
        this.loading = false;
      }
    },
    
    logout() {
      this.token = null;
      localStorage.removeItem('token');
    }
  }
});
