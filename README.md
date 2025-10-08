
# 🕹️ Projeto Mock-na-Prática – Jogos & SMS

## 📖 Descrição do Projeto
Este projeto é um **estudo de caso** usando **Java + Spring Boot + Mockito** para aplicar **testes unitários, stubs e mocks**.  
A regra de negócio simulada envolve um **sistema de jogos**, onde após a **finalização dos jogos da semana anterior**, o **vencedor é salvo no banco de dados** e um **SMS de notificação é enviado**.

⚠️ **Regras de Negócio Importantes:**
1. Todos os jogos da **semana anterior** devem ser finalizados.
2. Os jogos **precisam ser salvos no banco** antes de qualquer envio de SMS.
3. O SMS **só é enviado ao vencedor** depois que o jogo foi salvo.
4. **Jamais** deve-se enviar SMS sem que o jogo e o vencedor tenham sido persistidos.

---

## 🏗️ Estrutura Implementada

### 🟢 Modelos
- **`Jogo`** → Representa um jogo, com participantes, resultados e status (finalizado ou não).
- **`Participante`** → Cada jogador do jogo.
- **`Resultado`** → Pontuação dos participantes.
- **`Juiz`** → Responsável por julgar e definir primeiro e último colocado.
- **`Pagamento`** → Classe auxiliar (não alterada).
- **`Sms`** *(novo)* → Representa um SMS enviado ao vencedor (contém **destinatário**, **mensagem**, **status enviado**).

### 🟢 Serviços
- **`SmsService`** *(novo)* → Simula o envio do SMS para o vencedor do jogo.

### 🟢 DAO (Acesso a Dados)
- **`JogoDao`** → Conexão real com banco MySQL.
- **`JogoDaoFalso`** → Implementação em memória para testes.
- **`SmsDao`** *(novo)* → Simula a persistência do histórico de SMS.

### 🟢 Lógica Principal
- **`FinalizaJogoComSms`** *(novo)* → Responsável por:
  1. Buscar os jogos **em andamento**.
  2. Finalizar os que começaram na semana anterior.
  3. **Salvar** os jogos finalizados.
  4. Identificar o **vencedor** de cada jogo.
  5. Criar e **salvar o SMS** no histórico.
  6. **Enviar SMS** ao vencedor.

---

## ✅ Testes Unitários Implementados
Usando **JUnit 5** e **Mockito** para simular dependências e verificar comportamentos:

### 🔹 `FinalizaJogoComSmsTest`
- **`deveFinalizarESalvarAntesDeEnviarSms`**
  - Garante que:
    - O jogo é finalizado.
    - O jogo é salvo no banco antes do envio do SMS.
    - O SMS é salvo e enviado **na ordem correta** usando `InOrder`.
- **`naoDeveEnviarSmsSeNaoHouverJogos`**
  - Garante que **nenhum SMS é enviado** se não há jogos para finalizar.

### 🔹 Outras Classes de Teste Existentes
- `JogoTest` → Testa regras de pontuação dos jogos.
- `JulgamentoTest` → Testa julgamento de primeiro e último colocado.
- `FinalizaJogoTest` → Testa a finalização sem SMS.
- `TesteUnidade2ApplicationTests` → Teste básico de contexto Spring Boot.

---

## 🔧 Tecnologias Utilizadas
- ☕ **Java 17+**
- 🌱 **Spring Boot**
- 🧪 **JUnit 5**
- 🕵️ **Mockito**
- 🗄️ **DAO em memória** e **DAO com JDBC/MySQL**

---

## 🚀 Como Executar
1. Clone o repositório ou extraia os arquivos.
2. Instale as dependências via Maven:
   ```bash
   mvn clean install
   ```
3. Execute os testes:
   ```bash
   mvn test
   ```

---

## 📂 Estrutura de Pastas
```
src
 ├── main
 │   ├── java
 │   │   └── br.com.valueprojects.mock_spring
 │   │       ├── model          # Modelos (Jogo, Sms, etc.)
 │   │       ├── service        # SmsService
 │   │       └── infra          # DAO do Jogo e SMS
 │   └── resources
 └── test
     └── java
         └── br.com.valueprojects.mock_spring
             ├── FinalizaJogoComSmsTest.java
             ├── JogoTest.java
             ├── JulgamentoTest.java
             └── ...
```

---

## 📝 Exemplo de Fluxo
1. O **`FinalizaJogoComSms`** busca jogos não finalizados.
2. Verifica se são da **semana anterior** e os **finaliza**.
3. **Salva** os jogos no DAO.
4. Descobre o **vencedor** do jogo.
5. Cria um **SMS** com a mensagem de vitória.
6. **Salva** o SMS no histórico.
7. **Envia** o SMS ao vencedor.

---

## 🏆 O que Aprendemos
- Aplicação de **TDD (Test-Driven Development)**.
- Uso de **Mocks e Stubs** para isolar dependências.
- Verificação de **ordem de execução** com `InOrder` do Mockito.
- Boas práticas de **injeção de dependência** em testes.

---

## ✨ Observação
O projeto é apenas uma **simulação didática**, não envia SMS de verdade.  
Ideal para **aprender testes com regras de negócio reais**.
