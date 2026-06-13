# API RESTful: Autenticação Stateless com JWT e OAuth2

Este repositório contém a Prova de Conceito (PoC) desenvolvida para a disciplina de Engenharia de Software. O objetivo do projeto é demonstrar a implementação de uma arquitetura de segurança *stateless* utilizando **Spring Boot 3**, **JSON Web Tokens (JWT)** e delegação de autorização via **Google OAuth2**.

## Tecnologias Utilizadas

* **Java 25**
* **Spring Boot 3.2.x** (Web, Security)
* **Spring Security 6** (Filtros de cadeia e OAuth2 Client)
* **JJWT (Java JWT 0.12.5)** para geração e validação de assinaturas HMAC-SHA256
* **Maven** (Gerenciador de dependências)

## Pré-requisitos para Execução

Para rodar este projeto localmente, você precisará ter instalado:

* [Java Development Kit (JDK) 25+](https://adoptium.net/)
* Uma conta no [Google Cloud Console](https://console.cloud.google.com/) para gerar as credenciais OAuth2.

### Configurando o Google OAuth2

1. Crie um projeto no Google Cloud Console.
2. Navegue até **APIs e Serviços > Credenciais**.
3. Crie um **ID do cliente OAuth** (Tipo: Aplicativo da Web).
4. Adicione `http://localhost:8080` às *Origens JavaScript autorizadas*.
5. Adicione `http://localhost:8080/login/oauth2/code/google` aos *URIs de redirecionamento autorizados*.
6. Guarde o **Client ID** e o **Client Secret** gerados.

## Como Rodar o Projeto

**ATENÇÃO:** Por motivos de segurança, as chaves do Google não estão hardcoded no código fonte. Elas devem ser injetadas via variáveis de ambiente no momento da execução, ou adicionadas no `application.properties`.

### 1. Clone o repositório

```bash
git clone https://github.com/bgzitos/Prospeccao-Tecnologica-EngenhariaDeSoftware.git
cd Prospeccao-Tecnologica-EngenhariaDeSoftware
```

### 2. Execute a aplicação passando as variáveis de ambiente

Substitua com suas chaves reais do Google caso não tenha feito as alterações no `application.properties`:

```bash
env GOOGLE_CLIENT_ID="seu_client_id_aqui" GOOGLE_CLIENT_SECRET="seu_client_secret_aqui" ./mvnw clean spring-boot:run
```

A API iniciará na porta **8080**. Também é possível iniciar rodando o arquivo principal do projeto **JwtDemoApplication**.

## Como Testar as Funcionalidades

### 1. Testando o Bloqueio de Segurança (Sem Token)

Tente acessar o recurso protegido diretamente pelo terminal. O Spring Security deverá interceptar a chamada e retornar um erro **403 Forbidden**.

```bash
curl -i http://localhost:8080/api/recurso-protegido
```

### 2. Realizando o Login com o Google (OAuth2)

Como o OAuth2 exige interação visual para aprovação, este teste deve ser feito pelo navegador.

Acesse a seguinte URL:

```text
http://localhost:8080/oauth2/authorization/google
```

Você será redirecionado para a tela de login do Google. Após a autenticação com sucesso, o backend irá gerar o token JWT e redirecionar para a aplicação frontend, passando o token na URL:

```text
http://localhost:5173/login/sucesso?token=eyJhbGciOiJIUzI1NiJ9...
```

Copie a string do token gerado na URL.

### 3. Acessando a Rota Protegida (Com Token Válido)

Agora, faça a requisição para o recurso protegido enviando o token copiado dentro do cabeçalho `Authorization` com o prefixo `Bearer`:

```bash
curl -i -H "Authorization: Bearer COLE_O_SEU_TOKEN_AQUI" http://localhost:8080/api/recurso-protegido
```

#### Resposta Esperada (200 OK)

```text
Acesso liberado! O token foi validado com sucesso. Usuário logado: seu-email@gmail.com
```

## Considerações Finais

Esta aplicação demonstra uma arquitetura moderna de autenticação baseada em:

- OAuth2 para autenticação federada com o Google;
- JWT para autorização stateless;
- Spring Security 6 para proteção de rotas;
- Backend desacoplado do frontend, permitindo integração com aplicações SPA modernas.

---

Desenvolvido como requisito de avaliação para prospecção de tecnologias em arquiteturas backend modernas.