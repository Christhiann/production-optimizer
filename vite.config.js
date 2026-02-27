import { defineConfig } from 'vite'
import vue from '@vitejs/plugin-vue'
import { fileURLToPath, URL } from 'node:url'

export default defineConfig({
  plugins: [vue()],
  resolve: {
    alias: {
      '@': fileURLToPath(new URL('./src', import.meta.url))
    }
  },
  server: {
    proxy: {
      '/raw-materials': { target: 'http://localhost:8080', changeOrigin: true },
      '/products': { target: 'http://localhost:8080', changeOrigin: true },
      '/compositions': { target: 'http://localhost:8080', changeOrigin: true },
      '/suggestions': { target: 'http://localhost:8080', changeOrigin: true }
    }
  },
  test: {
    globals: true,
    environment: 'jsdom'
  }
})
