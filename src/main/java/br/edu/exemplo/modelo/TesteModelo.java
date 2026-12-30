package br.edu.exemplo.modelo;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.LocalDateTime;
import java.util.List;

public class TesteModelo
{
    public static void main(String[] args)
    {
        Evento e1 = new Evento(new BigDecimal("80"), 15,
        "E001", "Show", "Show de teste", "Teatro",
        LocalDate.of(2026, 11, 14), LocalTime.of(19, 0),
        120, 25); 
        Evento e2 = new Evento(new BigDecimal("49.99"), 10, "EE02", "Cinema", "Vingadores", 
        "Shopping", LocalDate.of(2026, 07, 9), LocalTime.of(17, 30),
        30, 10) ; 
        Ingresso i1 = new Inteira("1", "Leonardo", "12938279887", e1);
        Ingresso i2 = new MeiaEntrada("2", "João", "11111111111", e1, "Estudante");
        Ingresso i3 = new VIP("3", "Sofia", "12121212122", e1);
        Ingresso i4 = new Promocional("4", "Jorge", "12312312312", e1);
        Ingresso i5 = new Inteira("5", "Julio", "43434343433", e2);
        Ingresso i6 = new MeiaEntrada("6", "Eduardo", "34343434343", e2, "Estudante");
        Ingresso i7 = new VIP("7", "Maria", "54545454545", e2);
        Ingresso i8 = new Promocional("8", "Cintia", "65656565656", e2);

        System.out.println(i1.calcularPreco());
        System.out.println(i2.calcularPreco());
        System.out.println(i3.calcularPreco());
        System.out.println(i4.calcularPreco());
        System.out.println(i1.permiteEntradaAntecipada());
        System.out.println(i2.permiteEntradaAntecipada());
        System.out.println(i3.permiteEntradaAntecipada());
        System.out.println(i4.permiteEntradaAntecipada());

        System.out.println(i5.calcularPreco());
        System.out.println(i6.calcularPreco());
        System.out.println(i7.calcularPreco());
        System.out.println(i8.calcularPreco());
        System.out.println(i5.permiteEntradaAntecipada());
        System.out.println(i6.permiteEntradaAntecipada());
        System.out.println(i7.permiteEntradaAntecipada());
        System.out.println(i8.permiteEntradaAntecipada());

        Venda v1 = new Venda("V1", "Ana", LocalDateTime.of(2026, 10, 15, 10, 0),
        e1, List.of(i1, i2));
System.out.println("Venda criada: " + v1.getId());

        try 
        {
            Evento invalida = new Evento(new BigDecimal("-10"), 33,
        "E003", "Show", "Show de teste", "Campo",
        LocalDate.of(2026, 12, 14), LocalTime.of(19, 0),
        120, 25);
        } 
        catch (IllegalArgumentException e) 
        {
            System.out.println("Erro capturado: " + e.getMessage());
        }

        try
        {
            Evento invalida2 = new Evento(new BigDecimal("33.33"), 0,
        "E004", "Show", "Passagem de som", "Teatro",
        LocalDate.of(2026, 04, 14), LocalTime.of(19, 0),
        120, 25);
        }
        catch (IllegalArgumentException e)
        {
            System.out.println("Erro capturado: " + e.getMessage());
        }
        try
        {
            Ingresso repetido = new Inteira("9", "Ana", "12938279887", e1); // mesmo CPF de i1
            new Venda("V2", "Ana", LocalDateTime.now(), e1, List.of(i1, repetido));
        }
        catch (IllegalArgumentException e)
        {
            System.out.println("Erro capturado: " + e.getMessage());
        }
        try
        {
            Venda errada = new Venda("V3", "Jonas", LocalDateTime.now(), e1, List.of(i1, i5));
        }
        catch (IllegalArgumentException e)
        {
            System.out.println("Erro capturado: " +  e.getMessage()); 
        }
        try
        {
            new Venda("V4", "Maria", LocalDateTime.now(), e1, List.of());
        }
        catch (IllegalArgumentException e)
        {
            System.out.println("Erro capturado: " + e.getMessage());
        }
    }
}