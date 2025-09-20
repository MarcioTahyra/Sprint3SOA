# API de Recomendação de Investimentos - 3ESA

## Integrantes
- Gustavo Kenzo - 98481
- Vinícius Almeida Bernardino de Souza - 97888
- Márcio Hitoshi Tahyra - 552511

## Descrição do Projeto

Esta é uma API RESTful desenvolvida com **Spring Boot** que simula um sistema de recomendação de investimentos. A aplicação permite o gerenciamento completo de clientes e de ativos financeiros, e oferece uma funcionalidade central que sugere uma carteira de investimentos baseada no perfil de cada cliente.

### Funcionalidades Principais
- **Gerenciamento de Clientes**: CRUD completo para cadastrar, listar, atualizar e remover clientes.
- **Gerenciamento de Ativos**: CRUD para cadastrar e listar os ativos financeiros disponíveis.
- **Sistema de Recomendação**: Endpoint que recebe o perfil de um cliente e retorna uma lista de ativos recomendados (Conservador, Moderado, Agressivo).
- **Validação de Dados**: Validação robusta dos dados de entrada para garantir a integridade das informações.
- **Tratamento de Erros Centralizado**: Respostas de erro padronizadas e amigáveis para o consumidor da API.
- **Controle de Versão de Banco de Dados**: Utilização do Flyway para gerenciar as migrações do schema do banco de dados de forma automática e versionada.

---

## Tecnologias Utilizadas
- **Linguagem**: Java 21
- **Framework**: Spring Boot 3.3.4
- **Módulos Spring**: Spring Web, Spring Data JPA, Spring Boot Validation
- **Persistência**: Hibernate
- **Banco de Dados**: MySQL
- **Migrações**: Flyway
- **Build Tool**: Maven
- **Utilitários**: Lombok
- **Testes**: Postman

---

## Configuração e Execução

### Pré-requisitos
- Java JDK 21
- Apache Maven
- MySQL Server
- Postman

### Passos para Execução
1.  **Clone o repositório:**
    ```bash
    git clone <URL_DO_SEU_REPOSITORIO>
    cd <NOME_DO_PROJETO>
    ```

2.  **Configure o Banco de Dados:**
    - Crie um banco de dados no seu servidor MySQL.
      ```sql
      CREATE DATABASE projeto3esa;
      ```
    - Abra o arquivo `src/main/resources/application.properties` e configure as credenciais do seu banco de dados:
      ```properties
      # Configuração do Banco de Dados MySQL
      spring.datasource.url=jdbc:mysql://localhost:3306/projeto3esa
      spring.datasource.username=root
      spring.datasource.password=sua_senha_aqui

      # Configuração do JPA/Hibernate
      spring.jpa.hibernate.ddl-auto=validate
      spring.jpa.show-sql=true

      # Configuração do Flyway
      spring.flyway.baseline-on-migrate=true
      ```

3.  **Compile o projeto:**
    ```bash
    mvn clean install
    ```

4.  **Execute a aplicação:**
    ```bash
    mvn spring-boot:run
    ```
    A aplicação estará disponível em `http://localhost:8080`.

---


# CRUD

## Cliente
### Post Cliente + Erros
<img width="1481" height="546" alt="image" src="https://github.com/user-attachments/assets/c22fc233-83ed-486a-bad8-1cba7b8dc699" />
<img width="1475" height="534" alt="image" src="https://github.com/user-attachments/assets/f3364336-095a-4c74-a419-e6f0a576aa4e" />

### Get Clientes
<img width="1473" height="634" alt="image" src="https://github.com/user-attachments/assets/eac0ddec-ec15-4260-913d-edc8f0403838" />

### Put Cliente
<img width="1483" height="595" alt="image" src="https://github.com/user-attachments/assets/5876758e-c76a-4218-945c-b4212e977ab8" />

### Delete Cliente
<img width="1489" height="417" alt="image" src="https://github.com/user-attachments/assets/b76021fc-1ae2-461c-8c61-b1ffade9dd01" />
<img width="1484" height="543" alt="image" src="https://github.com/user-attachments/assets/3e8b5cd1-3a2a-4e48-97a3-8ae882d80b7f" />

## Ativo
### Get Ativos
<img width="1487" height="877" alt="image" src="https://github.com/user-attachments/assets/fe5c1c8b-88d8-47c9-9c87-6efea8e83378" />
<img width="1485" height="482" alt="image" src="https://github.com/user-attachments/assets/df1e5f8a-c810-4cfc-82d6-3daa44bdfbf9" />

### Post Ativo
<img width="1486" height="572" alt="image" src="https://github.com/user-attachments/assets/b8161d3f-882d-47f1-bea6-b96b99a4a25f" />

### Delete Ativo
<img width="1480" height="340" alt="image" src="https://github.com/user-attachments/assets/309ac02e-b818-40ad-9393-99335105a2f5" />
<img width="1475" height="605" alt="image" src="https://github.com/user-attachments/assets/8c1f4807-bda4-4c6b-8455-0dfb24714d8a" />

## Recomendação

### Post Recomendação
<img width="1491" height="615" alt="image" src="https://github.com/user-attachments/assets/a33b0ba3-485c-411b-8045-4fbb915b9c0c" />

## Arquitetura e Diagramas do Projeto

### Diagrama de Arquitetura em Camadas

```mermaid
graph TD;
    subgraph "Cliente"
        A["Usuário via Postman"]
    end

    subgraph "Aplicação Spring Boot"
        subgraph "Camada de Apresentação (API)"
            B["Controllers (RestController)"];
            F["Exception Handler (RestControllerAdvice)"];
        end

        subgraph "Camada de Negócio"
            C["Services (Service)"];
        end

        subgraph "Camada de Acesso a Dados"
            D["Repositories (Repository)"];
        end
    end

    subgraph "Banco de Dados"
        E[("MySQL Database (Flyway)")];
    end

    A --> B;
    B --> C;
    C --> D;
    D --> E;
    B -- Requisição Inválida --> F;
```

### Diagrama de Entidades (ER)

```mermaid
erDiagram
    CLIENTE ||--o{ CARTEIRA_ATIVO : "possui"
    ATIVO ||--o{ CARTEIRA_ATIVO : "compõe"

    CLIENTE {
        BIGINT id PK
        VARCHAR nome
        INT idade
        NUMERIC liquidez_disponivel
        VARCHAR perfil
        VARCHAR objetivo
    }

    ATIVO {
        BIGINT id PK
        VARCHAR nome
        VARCHAR risco
    }

    CARTEIRA_ATIVO {
        BIGINT cliente_id FK
        BIGINT ativo_id FK
        DECIMAL valor_alocado
        DATE data_aquisicao
    }
```

### Diagrama de Casos de Uso e Endpoints

```mermaid
graph TD;
    User["fa:fa-user Usuário da API"]

    subgraph "Casos de Uso"
        UC1("Gerenciar Clientes")
        UC2("Gerenciar Ativos")
        UC3("Obter Recomendação")
    end

    User --> UC1;
    User --> UC2;
    User --> UC3;

    subgraph "Endpoints da API"
        subgraph "Cliente Services"
            E1["POST /api/cliente"]
            E2["GET /api/cliente"]
            E3["PUT /api/cliente/{id}"]
            E4["DELETE /api/cliente/{id}"]
        end
        subgraph "Ativo Services"
            E5["POST /api/ativos"]
            E6["GET /api/ativos"]
        end
        subgraph "Recomendação Service"
            E7["POST /api/recomendacoes"]
        end
    end

    UC1 --> E1;
    UC1 --> E2;
    UC1 --> E3;
    UC1 --> E4;
    UC2 --> E5;
    UC2 --> E6;
    UC3 --> E7;
```
















