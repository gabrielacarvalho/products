<h1 align="center">
  <img src="./doc/logo.png" width=256 alt="place-service">
  <br />
  Place Service
</h1>

<p align="center"><i>"Api para detalhes de Produto"</i></p>

<p align="center">

  <a href="https://github.com/gabrielacarvalho/products/fork">
    <img height=26 alt="Crie um fork no github" src="https://img.shields.io/badge/Fork--Me-H?style=social&logo=github">
  </a>

</p>

# O que é?

Esta API fornece acesso a uma lista de produtos com detalhes como nome, descrição, preço e identificador único.

## 🔧 Funcionalidades principais:
- Listagem de produtos
- Consulta por ID
- Adição de produtos

# 🚀 Tecnologias utilizadas

Este projeto usa as seguintes tecnologias:

- [Temurin Open-JDK 17](https://adoptium.net/temurin/releases/)
- [Spring Boot](https://spring.io/projects/spring-boot)
- [Spring Dev tools](https://docs.spring.io/spring-boot/docs/1.5.16.RELEASE/reference/html/using-boot-devtools.html#:~:text=The%20spring%2Dboot%2Ddevtools%20module%20includes%20an%20embedded%20LiveReload%20server,and%20Safari%20from%20livereload.com.)
- [Spring Validation](https://www.baeldung.com/spring-boot-bean-validation)
- [Springdoc OpenAPI + Swagger UI](https://springdoc.org/) – Utilizado para gerar automaticamente a documentação interativa das rotas da API, facilitando testes e visualização dos endpoints diretamente via navegador.

# 🧠 Decisões de Design

Para a estrutura do projeto, foi adotado o padrão arquitetural **MVC (Model-View-Controller)**. Essa escolha se deu por ser uma abordagem simples, sólida e amplamente utilizada, especialmente adequada para projetos com requisitos não extremamente complexos. O MVC permite uma separação clara de responsabilidades, facilitando a manutenção e evolução da aplicação ao longo do tempo.

# 🤖 Uso de Inteligência Artificial

Durante o desenvolvimento, utilizei ferramentas de IA como apoio principalmente em duas frentes:
- **Auxílio na escrita de testes automatizados**, otimizando tempo e garantindo maior cobertura.
- **Apoio na elaboração deste README**, para garantir clareza, organização e completude das informações apresentadas.


# Como se instala?

Clonar o repositório:

```sh
git clone https://github.com/gabrielacarvalho/products.git
```

# Como se usa?

1. Clone o projeto
2. Rode o comando a baixo, do maven:

```sh
mvn clean install -DskipTests
```

3. rode o projeto na sua IDE
4. A aplicação ficará disponível na porta :8080
5. Para interagir:
   Acesse a rota do Swagger: http://localhost:8080/api-docs

# Rodando os testes

Execute o comando:

```sh
mvn test
```
# 📘 Documentação complementar

Para instruções mais detalhadas sobre como executar e testar a aplicação, consulte o arquivo [`run.md`](./run.md). Ele contém orientações passo a passo para facilitar o uso da API, especialmente útil para quem está iniciando ou deseja uma referência rápida.


# 📦 Rotas da API de Produtos

A API expõe três endpoints principais para interação com os produtos. Todas as rotas estão agrupadas sob o caminho base /products. 
- `POST /products` – Cadastrar um novo produto
Cria um novo produto no sistema. O corpo da requisição deve conter os dados do produto conforme o modelo abaixo.

## Exemplo de requisição:
```json
{
  "id": 12,
  "name": "notebook dell2",
  "description": "Notebook dell2",
  "price": 5000.0
}
```


Exemplo de resposta:
200 OK



`GET /products` – Listar todos os produtos
Retorna uma lista com todos os produtos cadastrados.
Exemplo de resposta:

```json
[
  {
    "id": 12,
    "name": "notebook dell2",
    "description": "Notebook dell2",
    "price": 5000.0
  }
]
```


`GET /products/{id}` – Buscar produto por ID
Retorna os detalhes de um produto específico com base no seu identificador.

Exemplo de requisição:
`GET /products/12`

Exemplo de resposta:

```json
{
  "id": 12,
  "name": "notebook dell2",
  "description": "Notebook dell2",
  "price": 5000.0
}
```



Essas rotas estão documentadas automaticamente via Swagger, permitindo testes interativos diretamente no navegador. Acesse o playground em:
http://localhost:8080/swagger-ui.html




