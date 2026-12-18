```markdown
# UFC API 🥊

API RESTful desenvolvida em **Java** com **Spring Boot** para gerenciamento de lutadores, registro de lutas e atualização automática de cartéis e rankings por categoria de peso.

O projeto foi construído com foco em boas práticas de arquitetura em camadas, encapsulamento de regras de negócio no `Service`, persistência com **Spring Data JPA** e documentação interativa via **Swagger/OpenAPI**.

---

## 🛠️ Tecnologias Utilizadas

* **Java 25**
* **Spring Boot** (Web & Data JPA)
* **H2 Database** (banco de dados em memória para desenvolvimento e testes)
* **Maven** (gerenciamento de dependências e build)
* **Springdoc OpenAPI / Swagger UI** (documentação e testes dos endpoints)
* **Git & GitHub**

---

## ⚙️ Funcionalidades e Regras de Negócio

### 1. Gestão de Lutadores (`/lutadores`)
* Cadastro de lutadores com validação de nome obrigatório.
* Pontuação inicial no ranking (`pontosRanking`) forçada automaticamente para `0`.
* Listagem de todos os lutadores cadastrados.
* Consulta de ranking dinâmico ordenado por pontuação dentro de cada categoria de peso.

### 2. Registro de Lutas (`/lutas`)
* **Validação de Matchmaking:**
	* Impede o registro de lutas entre o mesmo lutador (IDs iguais).
	* Garante que ambos os lutadores pertençam à mesma `CategoriaPeso`.
* **Atualização Automática de Cartel:**
	* Incrementa automaticamente `vitorias`, `derrotas`, `empates` ou `noContest` dos lutadores envolvidos conforme o resultado da luta.
* **Sistema de Pontuação no Ranking:**
	* Calcula e adiciona pontos ao vencedor de acordo com o método de vitória (`NOCAUTE`, `FINALIZACAO`, `DECISAO`, `EMPATE`, `NO_CONTEST`).
	* Aplica bônus extra de pontuação quando a luta é válida pelo cinturão (`disputaCinturao: true`).

---

## 🏗️ Arquitetura do Projeto

O projeto segue a separação de responsabilidades em camadas:

```text
src/main/java/ufc_api/
├── controller/       # Exposição dos endpoints REST (LutadorController, LutaController)
├── model/            # Entidades JPA (Lutador, Luta) e Enums (CategoriaPeso, MetodoVitoria)
├── repository/       # Interfaces JpaRepository (LutadorRepository, LutaRepository)
├── service/          # Regras de negócio, validações e pontuação (LutadorService, LutaService)
└── UfcApiApplication.java
```

---

## 📌 Endpoints da API

| Método | Endpoint | Descrição |
| :--- | :--- | :--- |
| `POST` | `/lutadores` | Cadastra um novo lutador |
| `GET` | `/lutadores` | Lista todos os lutadores cadastrados |
| `GET` | `/lutadores/ranking/{categoria}` | Retorna o ranking da categoria ordenado por pontos |
| `POST` | `/lutas` | Registra uma luta, valida as regras e atualiza cartéis e ranking |

---

## 🚀 Como Executar Localmente

1. **Clone o repositório:**
	 ```bash
	 git clone [https://github.com/DaviLuisello/ufc-api.git](https://github.com/DaviLuisello/ufc-api.git)
	 ```

2. **Acesse a pasta do projeto:**
	 ```bash
	 cd ufc-api
	 ```

3. **Execute a aplicação:**
	 Pelo terminal com Maven:
	 ```bash
	 ./mvnw spring-boot:run
	 ```
	 *(Ou execute diretamente a classe `UfcApiApplication.java` pela sua IDE — VS Code / IntelliJ / Eclipse).*

4. **Acesse a documentação interativa (Swagger UI):**
	 ```text
	 http://localhost:8080/swagger-ui.html
	 ```

---

## 🧪 Exemplo de Uso (Swagger UI)

### 1. Cadastrar dois lutadores (`POST /lutadores`)

Não é necessário enviar `id` nem `pontosRanking` — o banco gera o `id` e o `LutadorService` inicia `pontosRanking` com `0`.

```json
{
	"nome": "Alex Pereira",
	"apelido": "Poatan",
	"categoria": "PESO_PESADO",
	"vitorias": 14,
	"derrotas": 4,
	"empates": 0,
	"noContest": 0
}
```

```json
{
	"nome": "Ciryl Gane",
	"apelido": "Bon Gamin",
	"categoria": "PESO_PESADO",
	"vitorias": 15,
	"derrotas": 2,
	"empates": 0,
	"noContest": 1
}
```

### 2. Registrar uma luta (`POST /lutas`)

Informe apenas os IDs dos lutadores cadastrados:

```json
{
	"lutadorA": { "id": 1 },
	"lutadorB": { "id": 2 },
	"vencedor": { "id": 1 },
	"metodo": "NOCAUTE",
	"data": "2026-12-18",
	"disputaCinturao": true
}
```

*Métodos aceitos:* `NOCAUTE`, `FINALIZACAO`, `DECISAO`, `EMPATE`, `NO_CONTEST`.

### 3. Consultar o ranking (`GET /lutadores/ranking/PESO_PESADO`)

Após o registro da luta, os cartéis e os pontos de ranking são atualizados e ordenados automaticamente.

---

## 💡 Notas Técnicas

* O banco **H2** roda em memória, portanto os dados cadastrados são reiniciados sempre que a aplicação é encerrada.
* Os campos numéricos da entidade `Lutador` utilizam o tipo wrapper `Integer` (em vez de `int` primitivo) para garantir compatibilidade com desserialização parcial do Jackson (ex: enviar apenas `{ "id": 1 }` no registro de lutas) no Spring Boot 4.

---

## 🗺️ Próximos Passos (Roadmap)

* [ ] Adicionar banco de dados persistente (PostgreSQL).
* [ ] Implementar tratamento global de exceções (`@RestControllerAdvice`) para mensagens de erro mais amigáveis.
* [ ] Criar DTOs (*Data Transfer Objects*) para entrada e saída de dados nos controllers.
* [ ] Adicionar testes unitários e de integração com JUnit e Mockito.

---

## 👤 Autor

**Davi Luisello Leão Dias Vianna**  
Estudante de Engenharia de Software — Universidade de Brasília (UnB / FCTE)

* GitHub: [github.com/DaviLuisello](https://github.com/DaviLuisello)
* LinkedIn: [linkedin.com/in/davi-luisello-77a7093a9](https://www.linkedin.com/in/davi-luisello-77a7093a9)
```
