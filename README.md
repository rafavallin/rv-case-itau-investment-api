# rv-case-itau-investment-api

Projeto exemplo: microserviço RESTful em Spring Boot (Java 17) com arquitetura em camadas.

Endpoints principais:
- POST /api/investments
- GET /api/investments
- GET /api/investments/{id}
- PUT /api/investments/{id}
- DELETE /api/investments/{id}

Rodando localmente:
- Build: mvn clean package
- Rodar: java -jar target/rv-case-itau-investment-api-0.0.1-SNAPSHOT.jar

H2 console: http://localhost:8080/h2-console
Swagger UI: http://localhost:8080/swagger-ui.html

Observações:
- Projeto usa Spring Boot 2.7.x e Lombok.
- Substitua ou ajuste as configurações de banco para produção.
