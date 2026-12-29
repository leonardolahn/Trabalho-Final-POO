# Sistema de Gestão de Eventos e Ingressos
O sistema cadastra eventos com limites de capacidade e cota promocional, processa vendas atômicas de quatro modalidades de ingressos (via carga CSV e interface Vaadin) e gera consultas gerenciais sobre disponibilidade, receita e entrada antecipada
STATUS: EM DESENVOLVIMENTO

## Como executar
```bash
./mvnw spring-boot:run
```
Depois, abra http://localhost:8080.

## Decisões de modelagem
- Onde ficam preço-base e desconto: `preço-base` e `desconto` ficam na classe `Evento`, pois variam de um evento para outro.
- Onde ficará o criar(): no enum `Modalidade`. Como `Ingresso` é abstrata e não pode ser instanciada, o método usará a modalidade para criar a subclasse correta e devolvê-la como `Ingresso`. O enum também entregará à tela a lista de opções (`values()`), sem repeti-la.
- Arredondamento: preços com 2 casas após a vírgula, usando `RoundingMode.HALF_UP` (ex: 16,665 vira 16,67).
- Faixa aceita para o desconto: entre `1%` e `99%` de desconto. 
- Quando um evento será considerado passado: O evento é considerado passado a partir do instante exato do seu início `(data + horarioInicio)`, ou seja, no minuto exato do início (ex.: 19:00 em ponto) a venda já é bloqueada (!agora.isBefore(inicioEvento)).

## Esclarecimentos
### Pendentes com o professor
- ...