# Contratos e autorização observada

Estado após correções técnicas. **Não representa uma política de negócio aprovada.**
As regras usam caminhos exatos e a primeira correspondência prevalece. Não há
@EnableMethodSecurity; as anotações @PreAuthorize existentes não são ativadas.

| Método | Rota | Entrada / resposta | Autorização atual |
| --- | --- | --- | --- |
| POST | /auth/login | email, password / token | pública |
| POST | /auth/register | UserPostDto / 201 | pública; aceita roles (risco pendente) |
| GET | /users/{id} | id / UserResponseDto | negada pelo fallback |
| PUT | /users | UserPutDto / 204 | autenticado; regra ADMIN posterior é sombreada |
| DELETE | /users/{id} | id / 204 | negada pelo fallback |
| GET | /vehicles/{id} | id / VehicleResponseDto | negada pelo fallback |
| POST, PUT | /vehicles | DTO da operação / DTO ou 204 | autenticado |
| DELETE | /vehicles/{id} | id / 204 | negada pelo fallback |
| GET | /services | lista de ServicoResponseDto | autenticado |
| GET | /services/{id} | id / ServicoResponseDto | negada pelo fallback |
| POST, PUT | /services | DTO da operação / DTO ou 204 | autenticado, apesar das anotações ADMIN |
| DELETE | /services/{id} | id / 204 | negada pelo fallback |
| GET | /schedulings?status=PENDENTE&page=0&size=20 | filtro e paginação / página de DTOs | autenticado |
| GET | /schedulings/{id} | id / SchedulingResponseDto | negada pelo fallback |
| POST, PUT | /schedulings | DTO da operação / DTO ou 204 | autenticado |
| POST | /schedulings/update-status | JSON idScheduling, status / 202 | ADMIN |
| DELETE | /schedulings/{id} | id / 204 | negada pelo fallback |

Campos dos DTOs: User (id, name, phone, email); Vehicle (id, model, year, name, km,
brand, plate); Servico (id, name, shortDescription, description, value,
durationInMinutes); Scheduling (id, data, time, status). Relações não são expandidas.
Ainda faltam decisões sobre quais identificadores relacionados devem ser expostos.

O filtro retorna 401 para token ausente, inválido, expirado ou usuário não encontrado.
Não existe verificação de propriedade dos recursos. Cadastro público com roles,
rotas excessivamente permissivas e rotas bloqueadas são pendências críticas da
revisão de negócio. Este ambiente local não deve ser interpretado como autorização
validada para publicação.
