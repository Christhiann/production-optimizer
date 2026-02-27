# Production Optimizer

Sistema de gerenciamento de insumos e otimização de produção industrial, com backend em Spring Boot, frontend em Vue.js 3 e banco de dados PostgreSQL — tudo containerizado com Docker.

## Stack

**Backend:** Java 21 · Spring Boot 4 · Spring Data JPA · PostgreSQL  
**Frontend:** Vue.js 3 · Composition API · Axios  
**Infra:** Docker · Docker Compose

## Como rodar

### Pré-requisitos
- [Docker](https://www.docker.com/) instalado

### Passos
```bash
git clone https://github.com/seu-usuario/production-optimizer.git
cd production-optimizer
docker-compose up --build
```

Aguarde todos os containers subirem e acesse:

| Serviço | URL |
|--------|-----|
| Frontend | http://localhost |
| API | http://localhost:8080 |

## Endpoints da API

| Método | Rota | Descrição |
|--------|------|-----------|
| GET | `/raw-materials` | Listar matérias-primas |
| POST | `/raw-materials` | Cadastrar matéria-prima |
| GET | `/products` | Listar produtos |
| POST | `/products` | Cadastrar produto |
| GET | `/compositions` | Listar composições |
| POST | `/compositions` | Cadastrar composição |
| GET | `/suggestions` | Calcular otimização de produção |

## Funcionalidades

- Cadastro de matérias-primas com estoque
- Cadastro de produtos com composição de insumos
- Cálculo automático de otimização de produção com base no estoque disponível

## Estrutura do projeto
```
production-optimizer/
├── src/                  → Backend Spring Boot
├── frontend/             → Frontend Vue.js 3
├── init.sql              → Script de criação do banco
├── Dockerfile            → Build do backend
└── docker-compose.yml    → Orquestração dos containers
```


