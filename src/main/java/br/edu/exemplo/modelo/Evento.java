package br.edu.exemplo.modelo;
import java.math.BigDecimal;

public class Evento
{
    // declaração do atributo de preço do evento
    private final BigDecimal precoBase;
    private final int descontoPromocionalPercentual;

    public Evento(BigDecimal precoBase, int descontoPromocionalPercentual)
    {
        // se o preço for nulo ou for negativo, chama a exceção
        if (precoBase == null || precoBase.compareTo(BigDecimal.ZERO) < 0)
        {
            throw new IllegalArgumentException("Preço inválido");
        }

        // Se o desconto percentual for <= a 0 e >= a 100, lança a exceção
        if (descontoPromocionalPercentual <= 0 || descontoPromocionalPercentual >= 100)
        {
            throw new IllegalArgumentException("Desconto percentual inválido");
        }

        this.precoBase = precoBase;
        this.descontoPromocionalPercentual = descontoPromocionalPercentual;
    }

    // getters
    public BigDecimal getPrecoBase()
    {
        return precoBase;
    }

    public int getDescontoPromocionalPercentual()
    {
        return descontoPromocionalPercentual;
    }
}