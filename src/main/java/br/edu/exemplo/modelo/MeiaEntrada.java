package br.edu.exemplo.modelo;
import java.math.BigDecimal;
import java.math.RoundingMode;

public class MeiaEntrada extends Ingresso
{
    private final String justificativa;
    
    // construtor público pois a classe pode ser instanciada
    public MeiaEntrada(String id, String participanteNome,
                    String participanteCpf, Evento evento, String justificativa)
    {
        super(id, participanteNome, participanteCpf, evento);
        // Caso a justificativa estiver vazia ou com espaços em branco, chama a exceção
        if (justificativa == null || justificativa.isBlank())
        {
            throw new IllegalArgumentException("Justificativa inválida");
        }

        this.justificativa = justificativa;
    }

    // método abstract obrigatório em todas as classes filhas
    // calcular o preço do ingresso conforme o seu tipo
    // usa o método multiply para multiplicar dois objetos BigDecimal
    // nesse o critério de meia entrada é o valor x 50%
    // é usado pois o BigDecimal é imutável, então é criado um novo
    // usa o método setScale para determinar duas casas depois da vírgula
    // e arredondamento padrão (RoundingMode.HALF_UP)
    @Override
    public BigDecimal calcularPreco()
    {
        return evento.getPrecoBase().multiply(new BigDecimal("0.50"))
                                    .setScale(2, RoundingMode.HALF_UP);
    }

    // método abstract obrigatório em todas as classes filhas
    // ingresso meia entrada não permite entrada antecipada
    @Override
    public boolean permiteEntradaAntecipada()
    {
        return false;
    }

    // getters
    public String getJustificativa()
    {
        return justificativa;
    }
}