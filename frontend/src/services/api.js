import axios from 'axios';

// Hardcoded to the live Render backend to bypass Vercel environment variable lookup issues
const API_URL = 'https://sai-iconic-2-backend.onrender.com/api';

const api = axios.create({
  baseURL: API_URL,
  headers: {
    'Content-Type': 'application/json',
  },
});

// Attach the admin token to API requests when one exists.
// The Spring Boot backend will validate this token.
api.interceptors.request.use(
  (config) => {
    const token = sessionStorage.getItem('sai_admin_token');

    if (token) {
      config.headers.Authorization = `Bearer ${token}`;
    }

    return config;
  },
  (error) => Promise.reject(error)
);

export default api;
