# Regras de Negócio e Requisitos — Sistema de Gestão de Eventos e Ingressos

## Regras de Negócio (R1 – R25)

### Eventos (seção 3.1)

- **R1:** Cada evento possui identificador único, título, descrição, data, horário de início, local, capacidade máxima e preço-base.
- **R2:** Todos os eventos oferecem as quatro modalidades fixas: inteira, meia-entrada, VIP e promocional.
- **R3:** A capacidade máxima limita a soma de todos os ingressos vendidos para o evento.
- **R4:** Eventos passados podem ser consultados, mas não aceitam novas vendas.
- **R5:** Não podem existir eventos com o mesmo identificador.
- **R6:** Eventos podem ser cadastrados, mas não podem ser editados ou excluídos após o cadastro.

### Modalidades e polimorfismo (seções 3.2 e 3.3)

- **R7:** **Inteira:** 100% do preço-base, sem exigência adicional.
- **R8:** **Meia-entrada:** 50% do preço-base, exigindo justificativa (ex: estudante ou idoso).
- **R9:** **VIP:** 150% do preço-base, com direito à entrada antecipada (60 minutos antes do início).
- **R10:** **Promocional:** preço-base com desconto percentual, respeitando a cota de ingressos promocionais do evento.
- **R11:** O percentual de desconto e o limite promocional são configurados individualmente por evento; as quatro modalidades são as mesmas em todos os eventos.
- **R12:** É obrigatório definir a classe abstrata `Ingresso` com quatro subclasses concretas (`Inteira`, `MeiaEntrada`, `VIP` e `Promocional`, ou equivalentes), implementando polimorficamente `BigDecimal calcularPreco()` e `boolean permiteEntradaAntecipada()`, sem centralizar cálculos em testes de tipo.

### Entrada antecipada (seção 3.4)

- **R13:** A entrada antecipada é um benefício exclusivo do ingresso VIP (até 60 minutos antes do início do evento).
- **R14:** Não há controle de portões, simulação de autorização, registro de entradas ou verificação de horários pela interface; o comportamento serve para consultas gerenciais.

### Vendas e ingressos individuais (seção 3.5)

- **R15:** Cada venda tem identificador único, evento, nome do comprador, data/hora da operação e uma coleção de um ou mais ingressos individuais (podendo misturar modalidades).
- **R16:** Cada ingresso identifica nome e CPF de quem vai utilizá-lo (pode diferir do comprador); não há cadastro separado de clientes ou participantes.
- **R17:** Cada ingresso pertence a uma única venda e a um único evento (o evento da venda), possuindo identificador único.
- **R18:** O mesmo CPF pode aparecer em vendas diferentes, mas não pode se repetir entre os ingressos de uma mesma venda.
- **R19:** Para meia-entrada, registra-se a justificativa da elegibilidade, sem necessidade de verificação documental.
- **R20:** O valor total da venda corresponde à soma dos preços de todos os ingressos que a compõem, calculados polimorficamente segundo o tipo concreto de cada ingresso.
- **R21:** A venda deve ser validada como um todo antes de ser registrada: se qualquer ingresso violar capacidade, cota promocional ou outra regra, nenhum ingresso da venda será incluído.
- **R22:** Não é permitido vender ingressos para eventos passados; não haverá cancelamento, reembolso nem pagamento eletrônico.
- **R23:** O CPF será tratado como identificador textual de 11 dígitos, preservando zeros à esquerda, sem exigência de validação dos dígitos verificadores.

### Disponibilidade (seção 3.6)

- **R24:** A disponibilidade geral de um evento corresponde à capacidade máxima menos a quantidade total de ingressos vendidos.
- **R25:** A disponibilidade promocional também depende da cota promocional remanescente, mantendo coerência com as vendas registradas.

---

## Requisitos Funcionais e Técnicos (seções 04 a 07)

### Funcionalidades Mínimas (seção 04)

- **RF1:** Listar eventos e consultar seus detalhes.
- **RF2:** Cadastrar um novo evento, incluindo os parâmetros da modalidade promocional (percentual de desconto e cota).
- **RF3:** Registrar uma venda para um evento, informando o comprador e uma lista de ingressos de modalidades possivelmente diferentes, com nome e CPF de cada participante e, quando aplicável, justificativa.
- **RF4:** Impedir vendas que violem as regras de negócio, sem registrar parcialmente seus ingressos.
- **RF5:** Consultar vendas, seus ingressos individuais e a disponibilidade de determinado evento.
- **RF6:** Listar eventos futuros e eventos já realizados.
- **RF7:** Consultar a arrecadação e a ocupação de um evento.
- **RF8:** Disponibilizar pelo menos 4 das seguintes consultas gerenciais utilizando a API de coleções Java, expressões lambda e Stream API (como `filter`, `map`, `sorted`, `groupingBy` e `summingInt`, sem uso artificial):
  - Eventos futuros ordenados por data;
  - Eventos filtrados por período ou local;
  - Quantidade de ingressos vendidos por evento;
  - Arrecadação total por evento;
  - Arrecadação agrupada por modalidade;
  - Ranking de eventos por quantidade de ingressos vendidos;
  - Percentual de ocupação de cada evento;
  - Modalidade mais vendida em um evento;
  - Quantidade de participantes com direito à entrada antecipada, por evento.

### Requisitos Técnicos, Carga e Entrega (seções 04 a 07)

- **RT1 (Esclarecimento de requisitos — seção 04):** Se alguma regra de negócio necessária à implementação não estiver definida de forma suficiente, formular a dúvida e solicitar esclarecimento ao professor antes de assumir um comportamento, documentando as decisões no `README.md`.
- **RT2 (Dados iniciais e carga — seção 05):** Carregar os dados de demonstração obrigatoriamente a partir dos arquivos CSV fornecidos (`eventos.csv`, `modalidades_evento.csv`, `vendas.csv` e `ingressos.csv` separados por `;`, com cabeçalho na primeira linha e datas/horas no padrão ISO `AAAA-MM-DD` e `AAAA-MM-DDTHH:MM:SS`), usando ou adaptando o leitor Java disponibilizado e validando as regras de negócio durante a carga. A carga inicial deve permitir demonstrar imediatamente, sem digitação manual:
  - Eventos futuros e eventos passados;
  - Vendas com ingressos de modalidades diferentes na mesma venda;
  - Relatórios de vendas, ocupação e entrada antecipada.
- **RT3 (Arquitetura e tecnologias — seção 06):** Desenvolver em Java com interface Vaadin, mantendo os dados de trabalho em memória (sem exigência de banco de dados ou gravação das alterações em arquivos), com separação clara entre lógica de negócio e interface Vaadin, aplicando polimorfismo obrigatório na hierarquia de `Ingresso` e coleções/Streams nas consultas. Testes automatizados não são exigidos.
- **RT4 (Entrega e demonstração — seção 07):** Entregar o código-fonte em repositório Git, acompanhado de:
  - **`README.md`:** instruções de execução, breve explicação das decisões de modelagem e registro dos esclarecimentos de requisitos obtidos durante o desenvolvimento.
  - **Demonstração funcional pela interface Vaadin:** carga inicial de dados, realização de uma venda válida com ingressos de modalidades diferentes, bloqueio de uma tentativa de venda inválida e exibição das consultas gerenciais (incluindo a quantidade de participantes com direito à entrada antecipada).
  - **Defesa técnica:** explicação de um exemplo concreto de polimorfismo e de consultas com Stream API, além da defesa das decisões de implementação (classes, relacionamentos, herança, polimorfismo, coleções, Streams, regras e validações) por todos os integrantes.