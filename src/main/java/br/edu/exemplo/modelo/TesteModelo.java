package br.edu.exemplo.modelo;
import java.math.BigDecimal;
import java.math.RoundingMode;

public class TesteModelo
{
    public static void main(String[] args)
    {
        Evento e1 = new Evento(new BigDecimal("33.33"));
        Ingresso i1 = new Inteira("1", "Leonardo", "05490366010", e1);
        Ingresso i2 = new MeiaEntrada("2", "João", "11111111111", e1, "Estudante");

        System.out.println(i1.calcularPreco());
        System.out.println(i2.calcularPreco());
        System.out.println(i1.permiteEntradaAntecipada());
        System.out.println(i2.permiteEntradaAntecipada());

        try {
            Evento invalida = new Evento(new BigDecimal("-10"));
        } catch (IllegalArgumentException e) {
            System.out.println("Erro capturado: " + e.getMessage());
        }
            }
}