package br.edu.exemplo.modelo;
import java.math.BigDecimal;
import java.math.RoundingMode;

public class TesteModelo
{
    public static void main(String[] args)
    {
        Evento e1 = new Evento(new BigDecimal("33.33"), 20); 
        Ingresso i1 = new Inteira("1", "Leonardo", "12938279887", e1);
        Ingresso i2 = new MeiaEntrada("2", "João", "11111111111", e1, "Estudante");
        Ingresso i3 = new VIP("3", "Sofia", "12121212122", e1);
        Ingresso i4 = new Promocional("4", "Jorge", "12312312312", e1);

        System.out.println(i1.calcularPreco());
        System.out.println(i2.calcularPreco());
        System.out.println(i3.calcularPreco());
        System.out.println(i4.calcularPreco());
        System.out.println(i1.permiteEntradaAntecipada());
        System.out.println(i2.permiteEntradaAntecipada());
        System.out.println(i3.permiteEntradaAntecipada());
        System.out.println(i4.permiteEntradaAntecipada());

        try 
        {
            Evento invalida = new Evento(new BigDecimal("-10"), 33);
        } 
        catch (IllegalArgumentException e) 
        {
            System.out.println("Erro capturado: " + e.getMessage());
        }

        try
        {
            Evento invalida2 = new Evento(new BigDecimal("33.33"), 0);
        }
        catch (IllegalArgumentException e)
        {
            System.out.println("Erro capturado: " + e.getMessage());
        }
    }
}