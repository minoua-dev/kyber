# Kyber - Backend IoT

API para gerenciar ecossistemas de automação. O projeto centraliza o controle de dispositivos de diferentes provedores (Tuya, Sonoff) em uma interface unificada.

## Arquitetura

A estrutura implementada garante a separação de responsabilidades e facilita a transição para persistência real nas próximas etapas de desenvolvimento do projeto:

*   **Camadas:** Separação de organização em Domain, DTO, Service, Repository e Controller.
*   **DTOs:** Requests e Responses separados para proteger as entidades de domínio e filtrar dados enviados ao front-end.
*   **Negócio:** Lógica centralizada em Services, gerando UUIDs, tratamento e conversão de DTOs das entidades.
*   **Integridade:** Validação dos inputs com Jakarta Validation (ex: máscaras de MAC Address).

## Stacks
*   Java 17 / Spring Boot 3
*   Maven

## Endpoints
*   `GET /api/devices`: Listagem de dispositivos cadastrados.
*   `GET /api/providers`: Listagem de marcas/ecossistemas.
*   `POST /api/devices`: Registra um dispositivo vinculado a um provedor.
*   `POST /api/providers`: Cadastra um novo provedor.
