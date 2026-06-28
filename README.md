# Convite de aniversário — API

API REST em Java 21 e Spring Boot, organizada em camadas de domínio, aplicação e infraestrutura.

## Executar localmente

Requisitos: Java 21, Maven e Docker.

```bash
docker compose up -d
JAVA_HOME=$(/usr/libexec/java_home -v 21) mvn spring-boot:run
```

A API estará em `http://localhost:8080/api`. As migrations do Flyway criam o banco e os dados
iniciais. Acesso administrativo local: `admin@isabella.com` / `123456`.

As configurações podem ser sobrescritas por `DB_URL`, `DB_USER`, `DB_PASSWORD`, `FRONTEND_URL`,
`JWT_SECRET` e `JWT_EXPIRATION_MINUTES`. Em produção, defina obrigatoriamente um `JWT_SECRET` forte.

## Endpoints

- `GET /api/eventos/atual` — evento público
- `POST /api/confirmacoes` — confirmação pública
- `POST /api/auth/login` — autenticação
- `PUT /api/eventos/atual` — atualizar evento (JWT)
- `GET /api/confirmacoes` e `/resumo` — administração (JWT)
- `PATCH /api/confirmacoes/{id}/cancelamento` e `DELETE /api/confirmacoes/{id}` — administração (JWT)
