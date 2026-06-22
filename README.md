# Gestão de Produtos — Spring Boot API

![Java](https://img.shields.io/badge/Java-22-orange?style=flat-square&logo=java)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-4.0.6-brightgreen?style=flat-square&logo=springboot)
![SQLite](https://img.shields.io/badge/SQLite-003B57?style=flat-square&logo=sqlite&logoColor=white)
![Maven](https://img.shields.io/badge/Maven-C71A36?style=flat-square&logo=apachemaven&logoColor=white)
![License](https://img.shields.io/badge/license-MIT-blue?style=flat-square)

## 📌 Sobre o Projeto

API REST para gerenciamento de produtos desenvolvida como projeto de estudo de Spring Boot. Permite criar, listar, atualizar e deletar produtos, além de oferecer um conjunto abrangente de filtros de busca por nome, preço, quantidade e status. O projeto também inclui clientes de consumo prontos: um cliente Java com `RestTemplate` e duas páginas HTML/JavaScript que consomem a API diretamente do navegador.

## 🚀 Tecnologias Utilizadas

- **Java 22**
- **Spring Boot 4.0.6**
- **Spring Data JPA**
- **SQLite** (banco de dados embutido em arquivo)
- **Hibernate Community Dialects** (dialeto SQLite)
- **Bean Validation** (`jakarta.validation`)
- **Spring Boot DevTools**

## 🏗️ Arquitetura

O projeto segue a arquitetura em camadas padrão do Spring Boot:

```
src/main/java/com/produtoapi/
├── controller/
│   └── ProdutoController.java   # Recebe requisições HTTP, delega ao Service
├── service/
│   └── ProdutoService.java      # Regras de negócio e orquestração
├── repository/
│   └── ProdutoRepository.java   # Acesso ao banco via Spring Data JPA
├── model/
│   └── Produto.java             # Entidade JPA
├── client/
│   ├── CRUDJavaClient.java      # Cliente Java (RestTemplate)
│   ├── client-web-listagem.html # Cliente web — listagem de produtos
│   └── client-web-crud.html     # Cliente web — CRUD completo
└── runner/
    └── StartupRestClientRunner.java  # Runner que consome a API na inicialização
```

## 📋 Funcionalidades

- Cadastro, listagem, atualização e exclusão de produtos
- Cadastro em lote (lista de produtos em uma única requisição)
- Busca por nome: exata, contendo, começando com, terminando com, nome + status
- Busca por preço: exato, maior que, menor que, soma total de preços
- Busca por quantidade: exata, maior que, menor que
- Busca por status: exato, nulo, status + preço, status com valor padrão
- Contagem total de produtos cadastrados
- Dois clientes HTML/JS prontos para consumir a API no navegador

## 🔗 Endpoints

### CRUD

| Método | Endpoint | Descrição |
|--------|----------|-----------|
| `GET` | `/produtos` | Lista todos os produtos |
| `GET` | `/produtos/{id}` | Busca produto por ID |
| `POST` | `/produtos` | Cadastra um produto |
| `POST` | `/produtos/salvarLista` | Cadastra uma lista de produtos |
| `PUT` | `/produtos/{id}` | Atualiza um produto existente |
| `DELETE` | `/produtos/{id}` | Remove um produto |

### Busca por Nome

| Método | Endpoint | Parâmetro |
|--------|----------|-----------|
| `GET` | `/produtos/buscarPorNome` | `?valor=` |
| `GET` | `/produtos/buscarPorNomeContendo` | `?valor=` |
| `GET` | `/produtos/buscarPorNomeComecandoCom` | `?valor=` |
| `GET` | `/produtos/buscarPorNomeTerminandoCom` | `?valor=` |
| `GET` | `/produtos/buscarPorNomeEStatus` | `?nome=&status=` |

### Busca por Preço

| Método | Endpoint | Parâmetro |
|--------|----------|-----------|
| `GET` | `/produtos/buscarPorPreco` | `?valor=` |
| `GET` | `/produtos/buscarPorPrecoMaiorQue` | `?valor=` |
| `GET` | `/produtos/buscarPorPrecoMenorQue` | `?valor=` |
| `GET` | `/produtos/buscarPorPrecoTotal` | — |

### Busca por Quantidade

| Método | Endpoint | Parâmetro |
|--------|----------|-----------|
| `GET` | `/produtos/buscarPorQuantidade` | `?valor=` |
| `GET` | `/produtos/buscarPorQuantidadeMaiorQue` | `?valor=` |
| `GET` | `/produtos/buscarPorQuantidadeMenorQue` | `?valor=` |

### Busca por Status

| Método | Endpoint | Parâmetro |
|--------|----------|-----------|
| `GET` | `/produtos/buscarPorStatus` | `?valor=` |
| `GET` | `/produtos/buscarPorStatusPadrao` | `?valor=Disponível` (padrão) |
| `GET` | `/produtos/buscarPorStatusNulos` | — |
| `GET` | `/produtos/buscarPorPrecoEStatus` | `?preco=&status=` |
| `GET` | `/produtos/contarTotalDeProdutos` | — |

## 📨 Exemplos de Requisição

**Cadastrar produto**
```http
POST /produtos
Content-Type: application/json

{
  "nome": "Skate Profissional",
  "preco": 300.00,
  "quantidade": 50,
  "status": "Disponível"
}
```

**Atualizar produto**
```http
PUT /produtos/1
Content-Type: application/json

{
  "nome": "Skate Infantil",
  "preco": 100.69,
  "quantidade": 30,
  "status": "Disponível"
}
```

**Buscar por nome contendo**
```http
GET /produtos/buscarPorNomeContendo?valor=Skate
```

**Buscar produtos com preço maior que**
```http
GET /produtos/buscarPorPrecoMaiorQue?valor=100.00
```

**Resposta — produto**
```json
{
  "id": 1,
  "nome": "Skate Profissional",
  "preco": 300.00,
  "quantidade": 50,
  "status": "Disponível"
}
```

## 🌐 Clientes Incluídos

O projeto acompanha três clientes prontos para consumir a API:

| Cliente | Arquivo | Descrição |
|---------|---------|-----------|
| Java (RestTemplate) | `CRUDJavaClient.java` | Classe Java com métodos de listagem, criação, atualização e exclusão |
| Web — Listagem | `client-web-listagem.html` | Página HTML que exibe todos os produtos em tabela |
| Web — CRUD | `client-web-crud.html` | Página HTML com formulário completo de CRUD |

Para usar os clientes web, abra os arquivos diretamente no navegador com a API rodando em `http://localhost:8080`.

## 🧪 Testes

O projeto conta apenas com o teste de contexto gerado automaticamente pelo Spring Initializr (`contextLoads`), que verifica se a aplicação inicializa sem erros.

```bash
# Linux/macOS
./mvnw test

# Windows
mvnw.cmd test
```

## ▶️ Como Executar

**Pré-requisitos**
- Java 22+

**1. Clone o repositório**
```bash
git clone https://github.com/MarceloJustin/GestaoDeProdutosSpringBoot.git
cd GestaoDeProdutosSpringBoot
```

**2. Execute a aplicação**
```bash
# Linux/macOS
./mvnw spring-boot:run

# Windows
mvnw.cmd spring-boot:run
```

A API estará disponível em `http://localhost:8080/produtos`.

O banco de dados SQLite (`meu_banco_de_dados.db`) é criado automaticamente na raiz do projeto na primeira execução.

> Não é necessário instalar ou configurar banco de dados — o SQLite é embutido.

## 👨‍💻 Autor

**Marcelo Justin**

[![GitHub](https://img.shields.io/badge/GitHub-MarceloJustin-181717?style=flat-square&logo=github)](https://github.com/MarceloJustin)
[![LinkedIn](https://img.shields.io/badge/LinkedIn-marcelojustin-0A66C2?style=flat-square&logo=linkedin)](https://www.linkedin.com/in/marcelojustin)

## 📄 Licença

Este projeto está sob a licença MIT. Consulte o arquivo [LICENSE](LICENSE) para mais detalhes.
