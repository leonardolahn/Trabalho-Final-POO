package br.edu.exemplo.modelo;
import java.math.BigDecimal;
import java.math.RoundingMode;

public class VIP extends Ingresso
{
    // construtor da classe herda todos os atributos da mãe
    // construtor público porque a classe pode ser instanciada
    public VIP(String id, String participanteNome,
                    String participanteCpf, Evento evento)
    {
        super(id, participanteNome, participanteCpf, evento);
    }
    
    // método abstract obrigatório em todas as classes filhas
    // calcular o preço do ingresso conforme o seu tipo
    // usa o método multiply para multiplicar dois objetos BigDecimal
    // VIP custa 150% do preço-base
    // é usado pois o BigDecimal é imutável, então é criado um novo
    // usa o método setScale para determinar duas casas depois da vírgula
    // e arredondamento padrão (RoundingMode.HALF_UP)
    @Override
    public BigDecimal calcularPreco()
    {
        return evento.getPrecoBase().multiply(new BigDecimal("1.50"))
                                 .setScale(2, RoundingMode.HALF_UP);
    }

    // método abstract obrigatório em todas as classes filhas
    // ingresso VIP permite entrada antecipada
    @Override
    public boolean permiteEntradaAntecipada()
    {
        return true;
    }
}