<h1 align="center">🌱 Eco Path</h1>

<div align="center">

![Java](https://img.shields.io/badge/Java-21-orange?style=flat-square)
![Spring Boot](https://img.shields.io/badge/Spring_Boot-4.1.0-brightgreen?style=flat-square)
![Maven](https://img.shields.io/badge/Maven-Build-blue?style=flat-square)
![PostgreSQL](https://img.shields.io/badge/PostgreSQL-16-4169E1?style=flat-square)
![Redis](https://img.shields.io/badge/Redis-Cache-DC382D?style=flat-square)
![Status](https://img.shields.io/badge/Status-Em_Desenvolvimento-orange?style=flat-square)

</div>

## Sobre o Eco Path

Eco Path é uma API REST desenvolvida com Java 21 e Spring Boot para simular e otimizar rotas de mobilidade sustentável (caminhada e ciclismo) integrando dados de trajeto, meteorologia e qualidade do ar. O projeto foi pensado para tornar o planejamento de deslocamentos mais seguro, organizado e confiável, oferecendo recursos essenciais como:

- Simulação de rotas com suporte aos perfis **`FOOT_WALKING`** e **`CYCLING_REGULAR`** via **[OpenRouteService](EcoPathAPI/src/main/java/com/igor/EcoPathAPI/infrastructure/openRoute/OpenRouteAdapter.java)** e padrão **[Strategy](EcoPathAPI/src/main/java/com/igor/EcoPathAPI/strategy/RouteStrategy.java)**.
- Consulta de clima e classificação da qualidade do ar (`GOOD`, `MODERATE`, `POOR`, `HAZARDOUS`) via **[Open-Meteo](EcoPathAPI/src/main/java/com/igor/EcoPathAPI/infrastructure/openMeteo/OpenMeteoAdapter.java)**.
- Autenticação e autorização stateless com **Spring Security** e **JWT** (`auth0/java-jwt`).
- Cache de rotas com **Redis** e persistência de dados com **PostgreSQL 16** (configurados via `docker-compose.yaml`).
- Arquitetura organizada em camadas com **Ports & Adapters**, **DTOs** e testes unitários (`RouteServiceTest` e `UserServiceTest`).
- Tratamento global de exceções centralizado (**[GlobalExceptionHandler](EcoPathAPI/src/main/java/com/igor/EcoPathAPI/handler/GlobalExceptionHandler.java)**) e pipeline CI no GitHub Actions.

Eco Path é acessível, testado e oferece uma base sólida para aplicações modernas de mobilidade sustentável.

