# FactoryOS — Frontend Vue.js

Frontend para o sistema de gerenciamento de insumos e otimização de produção industrial.

## Stack
- **Vue.js 3** (Composition API)
- **Vue Router 4**
- **Pinia** (state management)
- **Vue I18n 9** (PT / EN)
- **Axios** (HTTP client)
- **Vitest** (unit tests)

## Setup

```bash
npm install
npm run dev        # http://localhost:5173
npm run test:unit  # run tests
npm run build      # production build
```

## Configuração da API

Por padrão o Vite faz proxy de `/api` para `http://localhost:8080`.

Para mudar o endereço do backend, edite `vite.config.js`:

```js
proxy: {
  '/api': {
    target: 'http://seu-backend:porta',
    changeOrigin: true
  }
}
```

## Endpoints esperados no backend

| Método | Rota | Descrição |
|--------|------|-----------|
| GET | `/api/raw-materials` | Listar matérias-primas |
| POST | `/api/raw-materials` | Criar matéria-prima |
| PUT | `/api/raw-materials/:id` | Editar |
| DELETE | `/api/raw-materials/:id` | Excluir |
| GET | `/api/products` | Listar produtos |
| POST | `/api/products` | Criar produto |
| PUT | `/api/products/:id` | Editar |
| DELETE | `/api/products/:id` | Excluir |
| GET | `/api/production/optimize` | Calcular otimização |

### Formato esperado — Produto

```json
{
  "id": 1,
  "code": "P-001",
  "name": "Engrenagem A",
  "price": 49.99,
  "composition": [
    { "rawMaterialId": 1, "quantity": 2 }
  ]
}
```

### Formato esperado — Resultado de Otimização

```json
[
  {
    "productCode": "P-001",
    "productName": "Engrenagem A",
    "quantityToProduce": 5,
    "unitPrice": 49.99,
    "totalRevenue": 249.95,
    "materialUsage": [
      { "materialId": 1, "materialName": "Aço", "quantityUsed": 10, "unit": "kg" }
    ]
  }
]
```

## Estrutura do projeto

```
src/
├── assets/       → CSS global (tema industrial escuro)
├── i18n/         → Traduções PT / EN
├── router/       → Rotas Vue Router
├── services/     → Camada de API (Axios)
├── stores/       → State management (Pinia)
├── views/        → Páginas
│   ├── DashboardView.vue
│   ├── RawMaterialsView.vue
│   ├── ProductsView.vue
│   └── ProductionView.vue
└── __tests__/    → Testes unitários (Vitest)
```

## Funcionalidades

- ✅ CRUD completo de Matérias-Primas
- ✅ CRUD completo de Produtos com composição
- ✅ Tela de Cálculo de Produção (otimização de receita)
- ✅ Internacionalização PT / EN
- ✅ Testes unitários dos stores
- ✅ Design industrial/profissional responsivo
