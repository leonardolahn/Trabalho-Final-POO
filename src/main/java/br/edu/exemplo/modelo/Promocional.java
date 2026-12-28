package br.edu.exemplo.modelo;
import java.math.BigDecimal;
import java.math.RoundingMode;

public class Promocional extends Ingresso
{
    // construtor da classe herda todos os atributos da mãe
    // construtor público porque a classe pode ser instanciada
    public Promocional(String id, String participanteNome,
                    String participanteCpf, Evento evento)
    {
        super(id, participanteNome, participanteCpf, evento);
    }

    @Override
    public BigDecimal calcularPreco()
    {
        // Desconto é (preço base * percentual) / 100
        // preço final é o preço base - desconto
        BigDecimal percentual = BigDecimal.valueOf(evento.getDescontoPromocionalPercentual());
        BigDecimal desconto = evento.getPrecoBase().multiply(percentual).movePointLeft(2);
        return evento.getPrecoBase().subtract(desconto)
                                    .setScale(2, RoundingMode.HALF_UP);
    }

    // método abstract obrigatório em todas as classes filhas
    // ingresso Promocional não permite entrada antecipada
    @Override
    public boolean permiteEntradaAntecipada()
    {
        return false;
    }
}
