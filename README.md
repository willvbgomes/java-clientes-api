[Spring Badge]: https://img.shields.io/badge/Spring%20Boot-6db33f?style=for-the-badge&logo=springboot&labelColor=000

<h1 align="center" style="font-weight: bold;">API de Gerenciamento de Clientes</h1>

<div align="center">

![spring][Spring Badge]

</div>

Uma API REST robusta para gerenciamento de clientes com **integração automática de endereço** via API do ViaCEP. O sistema otimiza o cadastro ao buscar dados de logradouro, bairro e cidade a partir do CEP informado.

## 📋 Índice

- [Funcionalidades](#white_check_mark-funcionalidades)
- [Tecnologias Utilizadas](#computer-tecnologias-utilizadas)
- [Arquitetura](#clipboard-arquitetura)
- [Como Executar](#rocket-como-executar)
- [Documentação da API](#book-documentação-da-api)
- [Estrutura de Erros](#warning-estrutura-de-erros)
- [Banco de Dados (Console H2)](#floppy_disk-banco-de-dados-console-h2)

---

## :white_check_mark: Funcionalidades

- **CRUD Completo de Clientes:** Criar, listar, buscar por ID, atualizar e excluir.
- **Consumo de API Externa:** Integração com [ViaCEP](https://viacep.com.br) usando o novo `RestClient` do Spring.
- **Persistência Inteligente:** Endereços são armazenados em uma tabela separada para evitar duplicidade (reuso de endereços já cadastrados).
- **Tratamento de Exceções Global:** Retornos padronizados para erros de validação e recursos não encontrados.
- **Validação de Dados:** Uso de Bean Validation para garantir integridade (ex: CEP com 8 dígitos).

---

## :computer: Tecnologias Utilizadas

- **Java 25**
- **Spring Boot 4.0.3**
- **Spring Data JPA** (Persistência)
- **H2 Database** (Banco de dados em memória para testes)
- **SpringDoc OpenAPI (Swagger)** (Documentação)
- **Lombok** (Produtividade)
- **Jakarta Validation** (Regras de negócio no DTO)

---

## :clipboard: Arquitetura

O projeto segue o padrão de camadas:

1. **Controller:** Exposição dos endpoints REST e documentação Swagger.
2. **Service:** Lógica de negócio, orquestração de salvamento e integração com ViaCEP.
3. **Repository:** Interface de comunicação com o banco de dados H2.
4. **Model/Entity:** Mapeamento objeto-relacional (JPA).
5. **DTO (Records):** Transferência de dados segura e imutável.

---

## :rocket: Como Executar

1. **Clone o repositório:**

```bash
git clone https://github.com/willvbgomes/java-clientes-api.git
```

2. **Certifique-se de ter o Maven instalado e execute:**

```bash
cd java-clientes-api
mvn clean install
mvn spring-boot:run
```

---

## :book: Documentação da API

A documentação interativa (Swagger) pode ser acessada em:

> **[http://localhost:8080/swagger-ui.html](https://www.google.com/search?q=http://localhost:8080/swagger-ui.html)**

### Principais Endpoints:

| Método     | Endpoint          | Descrição                                 |
| ---------- | ----------------- | ----------------------------------------- |
| **POST**   | `/customers`      | Cria um cliente (CEP busca endereço auto) |
| **GET**    | `/customers`      | Lista todos os clientes                   |
| **GET**    | `/customers/{id}` | Busca um cliente específico               |
| **PUT**    | `/customers/{id}` | Atualiza dados do cliente                 |
| **DELETE** | `/customers/{id}` | Remove um cliente                         |

---

## :warning: Estrutura de Erros

Em caso de erro, a API retorna um objeto padronizado:

```json
{
  "status": 400,
  "message": "Erro de validação: O CEP deve conter 8 caracteres (apenas números)",
  "timestamp": "2026-03-12T18:53:26"
}
```

---

## :floppy_disk: Banco de Dados (Console H2)

Para visualizar as tabelas em tempo real durante a execução:

- **URL:** `http://localhost:8080/h2-console`
- **JDBC URL:** `jdbc:h2:mem:clientes_db`
- **User:** `sa`
- **Password:** (em branco)
