# Sistema de Transferência Bancária

Implementação do desafio com Java 17, Spring Boot 3, JPA/Hibernate e PostgreSQL.

## Como executar (local)

1. **Pré-requisitos**: Java 17, Maven, Docker (opcional).
2. Suba o PostgreSQL rapidamente via Docker:
   ```bash
   docker compose up -d db
   ```
3. Rode a aplicação:
   ```bash
   ./mvnw spring-boot:run
   ```
4. Acesse o Swagger: `http://localhost:8080/swagger` (docs em `/api-docs`).

## Endpoints

- `POST /api/contas`
- `GET /api/contas`
- `GET /api/contas/{numeroConta}`
- `DELETE /api/contas/{numeroConta}`
- `POST /api/transferencias`
- `GET /api/transferencias`
- `GET /api/transferencias/conta/{numeroConta}`

## Regras de negócio cobertas

- Validações de cadastro (número único, nome ≥ 3, saldo ≥ 0).
- Transferência com validações (saldo suficiente, >0, contas distintas e existentes).
- Histórico de transferências (origem, destino, valor, data/hora) com filtro por conta.
- Exclusão de conta somente com saldo zero.

## Decisões técnicas

- Camadas **Controller → Service → Repository**.
- Exceções centralizadas em `RestExceptionHandler`.
- DTOs para entrada/saída e evitar exposição de entidades.
- `open-in-view=false` para boas práticas JPA.

## Bônus incluídos

- Swagger/OpenAPI.
- Docker Compose para banco.

## Testes

Inclua testes unitários com Mockito ou @SpringBootTest conforme necessidade (templates de teste podem ser adicionados).

## Banco de dados

Script DDL em `src/main/resources/schema.sql`.
