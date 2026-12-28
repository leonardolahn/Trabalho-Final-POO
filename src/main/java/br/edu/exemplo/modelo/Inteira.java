package br.edu.exemplo.modelo;
import java.math.BigDecimal;
import java.math.RoundingMode;

public class Inteira extends Ingresso
{
    // construtor da classe herda todos os atributos da mãe
    // construtor público porque a classe pode ser instanciada
    public Inteira(String id, String participanteNome,
                    String participanteCpf, Evento evento)
    {
        super(id, participanteNome, participanteCpf, evento);
    }

    // método abstract obrigatório em todas as classes filhas
    // calcular o preço do ingresso conforme o seu tipo
    // usa o método BigDecimal setScale para determinar duas casas depois da vírgula
    // e arredondamento padrão (RoundingMode.HALF_UP)
    @Override
    public BigDecimal calcularPreco()
    {
        return evento.getPrecoBase().setScale(2, RoundingMode.HALF_UP);
    }

    // método abstract obrigatório em todas as classes filhas
    // ingresso inteiro não permite entrada antecipada
    @Override
    public boolean permiteEntradaAntecipada()
    {
        return false;
    }
}