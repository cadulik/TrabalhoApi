# API de Tarefas – Trabalho (Back-end)

**Aluno:** Carlos Eduardo Lizarelli Rizzo Guerreiro  
**RU:** 4948497

Projeto em Java 17 + Spring Boot 3 + MySQL + Spring Data JPA.

## Como executar
1. MySQL ativo e acessível.
2. Ajuste `src/main/resources/application.properties` se necessário.
3. Execute:

```
mvn spring-boot:run
```

API em `http://localhost:8080`.

## Endpoints
- POST `/api/tarefas` – Criar tarefa
- GET  `/api/tarefas` – Listar todas
- GET  `/api/tarefas/{id}` – Buscar por ID
- PUT  `/api/tarefas/{id}` – Atualizar
- DELETE `/api/tarefas/{id}` – Remover

### Campos (JSON)
- `nome` (string)
- `dataEntrega` (yyyy-MM-dd)
- `responsavel` (string)
- `alunoNome` (string)
- `alunoRu` (string, numérico)

### Exemplo de criação
```json
{
  "nome": "Trabalho de Web Back-end",
  "dataEntrega": "2025-10-30",
  "responsavel": "Professor",
  "alunoNome": "Carlos Eduardo Lizarelli Rizzo Guerreiro",
  "alunoRu": "4948497"
}
```
