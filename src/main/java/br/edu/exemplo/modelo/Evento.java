package br.edu.exemplo.modelo;
import java.math.BigDecimal;

public class Evento
{
    // declaração do atributo de preço do evento
    private final BigDecimal precoBase;

    public Evento(BigDecimal precoBase)
    {
        // se o preço for nulo ou for negativo, chama a exceção
        if (precoBase == null || precoBase.compareTo(BigDecimal.ZERO) < 0)
        {
            throw new IllegalArgumentException("Preço inválido");
        }

        this.precoBase = precoBase;
    }

    // getters
    public BigDecimal getPrecoBase()
    {
        return precoBase;
    }
}