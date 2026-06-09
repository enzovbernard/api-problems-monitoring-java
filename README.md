# Problems Monitoring API - Sistema de Gerenciamento de Incidentes de Data Center

## Descrição do Projeto

A Problems Monitoring API é uma aplicação REST desenvolvida para o gerenciamento e monitoramento de incidentes em infraestruturas de Data Centers. O sistema permite supervisionar o status de setores (Racks), monitorar dados coletados por sensores, categorizar tipos de alertas, registrar ocorrências de incidentes e coordenar manutenções corretivas ou preventivas realizadas por funcionários.

A aplicação foi construída utilizando uma arquitetura em camadas com Java e Spring Boot, oferecendo endpoints documentados via Swagger/OpenAPI, validações de dados com Jakarta Validation e controle de acesso baseado em tokens JWT.

---

## Objetivo

O projeto tem como objetivo centralizar o fluxo de monitoramento de um ambiente de TI crítico, permitindo:

- Cadastro e inventário de Data Centers (Racks);
- Acompanhamento de sensores ativos e inativos;
- Classificação de criticidade de alertas por nível;
- Registro automatizado de alertas vinculados a sensores específicos;
- Gerenciamento de equipes de funcionários e atribuição de ordens de manutenção;
- Segurança de acesso utilizando controle de autenticação JWT.

---

## Tecnologias Utilizadas

- Java 21
- Spring Boot 3.4.3
- Spring Security
- Spring Data JPA
- H2 Database
- Swagger/OpenAPI (Springdoc)
- JWT Authentication (JJWT)
- Jakarta Validation
- Spring HATEOAS
- Maven

---

## Arquitetura

### Controller Layer
Responsável por expor os endpoints HTTP sob o prefixo `/api`, receber as requisições, interagir com os DTOs e injetar suporte a hipermídia (Links HATEOAS).

### Service Layer
Concentra todas as regras de negócio, validações lógicas e chamadas de criptografia de senhas.

### Repository Layer
Responsável pela comunicação direta e consultas ao banco de dados estendendo as interfaces do `JpaRepository`.

### Model Layer
Contém as entidades mapeadas pelo JPA que representam as tabelas do banco de dados.

### DTO Layer (Data Transfer Objects)
Implementado utilizando Java Records para garantir a imutabilidade completa e a segurança dos dados que trafegam entre o cliente e o servidor nas operações de Request e Response.

### Security Layer
Filtro dedicado (`OncePerRequestFilter`) encarregado de interceptar as requisições, validar o token JWT e estabelecer a sessão de autenticação stateless do usuário.

### Validation Layer / Exception Layer
Tratamento centralizado de erros via `@ControllerAdvice` para capturar exceções globais e validação de restrições de dados estruturais.

---

## Configuração e Execução

### Clonar o repositório

```bash
git clone https://github.com/enzovbernard/api-problems-monitoring-java
cd problems-monitoring
```

### Compilar o projeto

```bash
./mvnw clean install
```

No Windows:

```bash
mvnw.cmd clean install
```

### Executar a aplicação

```bash
./mvnw spring-boot:run
```

---

## Banco de Dados

A aplicação está configurada para utilizar o banco de dados em memória H2, ideal para avaliações rápidas.

O console do banco pode ser acessado localmente em:

`http://localhost:8080/h2-console`

A carga inicial de dados é feita automaticamente na inicialização através do arquivo `import.sql`.

---

## Autenticação

### 1 - Credenciais de teste pré-carregadas

| Campo | Valor |
|---------|---------|
| E-mail | carlos@dc.com |
| Senha correspondente em texto limpo | senha123 |

### Hash armazenado no banco

```sql
insert into T_PM_FUNCIONARIO (nm_funcionario, email_funcionario, tel_funcionario, cargo_funcionario, senha) values ('Carlos Silva', 'carlos@dc.com', '11999990001', 'Tecnico', '$2a$10$vYg6fNf1N6v.U9Kqj/tUDeEbyWwFfU6d9P6rG.Gf4Lz.Zuxr1P762');
```

### 2 - Realizar Login

```http
POST /api/login
```

### 3 - Inserir o token no Swagger

`http://localhost:8080/swagger-ui/index.html`

- Clicar em: Authorize
- Inserir: `Bearer seu_token_jwt`
- Confirmar

---

## Endpoints da API

### DataCenters

| Método | Endpoint | Descrição |
|----------|----------|----------|
| GET | /api/datacenters | Listar todos os Data Centers |
| GET | /api/datacenters/{id} | Buscar Data Center por ID |
| POST | /api/datacenters | Cadastrar um novo Data Center |
| PUT | /api/datacenters/{id} | Atualizar um Data Center existente |
| DELETE | /api/datacenters/{id} | Deletar um Data Center por ID |

### Funcionários

| Método | Endpoint | Descrição |
|----------|----------|----------|
| GET | /api/funcionarios | Retorna todos os funcionários cadastrados |
| GET | /api/funcionarios/{id} | Retorna um funcionário específico por ID |
| POST | /api/funcionarios | Cadastra um novo funcionário |
| PUT | /api/funcionarios/{id} | Atualiza dados de um funcionário |
| DELETE | /api/funcionarios/{id} | Remove um funcionário do sistema |

### Sensores

| Método | Endpoint | Descrição |
|----------|----------|----------|
| GET | /api/sensores | Lista todos os sensores mapeados |
| GET | /api/sensores/{id} | Busca um sensor por ID |
| POST | /api/sensores | Cadastra um sensor associado a um DataCenter válido |
| PUT | /api/sensores/{id} | Modifica dados estruturais ou status de atividade do sensor |
| DELETE | /api/sensores/{id} | Remove um sensor |

### Tipos de Alerta

| Método | Endpoint | Descrição |
|----------|----------|----------|
| GET | /api/tipos-alerta | Lista todas as categorizações de alertas disponíveis |
| GET | /api/tipos-alerta/{id} | Busca uma categoria por ID |
| POST | /api/tipos-alerta | Cadastra uma nova regra de alerta |
| PUT | /api/tipos-alerta/{id} | Edita uma categoria de alerta existente |
| DELETE | /api/tipos-alerta/{id} | Deleta uma categoria de alerta |

### Alertas

| Método | Endpoint | Descrição |
|----------|----------|----------|
| GET | /api/alertas | Exibe o histórico de todos os alertas disparados |
| GET | /api/alertas/{id} | Detalha um alerta específico por ID |
| POST | /api/alertas | Registra a ocorrência de um alerta no sistema |
| PUT | /api/alertas/{id} | Altera informações do alerta registrado |
| DELETE | /api/alertas/{id} | Exclui o registro de um alerta |

### Manutenções

| Método | Endpoint | Descrição |
|----------|----------|----------|
| GET | /api/manutencoes | Lista todas as ordens de manutenção cadastradas |
| GET | /api/manutencoes/{id} | Detalha uma manutenção por ID |
| POST | /api/manutencoes | Cria uma ordem de manutenção vinculada a um funcionário e a um alerta |
| PUT | /api/manutencoes/{id} | Atualiza o status ou dados da manutenção |
| DELETE | /api/manutencoes/{id} | Remove a ordem de manutenção |

---

## Links do Projeto

| Recurso | Link |
|----------|----------|
| Link de Deploy | https://api-problems-monitoring-java.onrender.com/swagger-ui/index.html |
| Vídeo de apresentação | https://www.youtube.com/watch?v=TNvaGqcwi-M |
| Documentação da API (Swagger UI) | http://localhost:8080/swagger-ui/index.html |

---

## Integrantes

| RM | Nome | Turma |
|------|------|------|
| RM562979 | Caio Kenzo Tayra | 2TDSPI |
| RM563000 | Enzo Vieira Bernardini | 2TDSPI |
| RM561857 | Nicolas Mota Cândido | 2TDSPI |
