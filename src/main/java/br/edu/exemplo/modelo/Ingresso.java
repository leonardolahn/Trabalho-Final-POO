package br.edu.exemplo.modelo; 
import java.math.BigDecimal;

public abstract class Ingresso // Ingresso declarada como abstrata
{
    // atributos protected do diagrama de classes
    protected final String id;                
    protected final String participanteNome;
    protected final String participanteCpf;
    protected final Evento evento;

    // construtor protected, pois ninguém instancia Ingresso diretamente
    protected Ingresso(String id, String participanteNome,
                    String participanteCpf, Evento evento)
    {
        // se o id for nulo ou com a String vazia ou com espaços em branco, lança a exceção
        if (id == null || id.isBlank())
        {
            throw new IllegalArgumentException("ID Obrigatória!");
        }
        
        // se o nome do participante for nulo ou com a String vazia ou com espaços em branco, lança a exceção
        if (participanteNome == null || participanteNome.isBlank())
        {
            throw new IllegalArgumentException("Nome do participante obrigatório!");
        }

        // se o CPF for nulo ou não tiver exatamente 11 caracteres, lança a exceção
        if (participanteCpf == null || !participanteCpf.matches("\\d{11}"))
        {
            throw new IllegalArgumentException("CPF Inválido.");
        }
        // se o evento não existir, lança a exceção
        if (evento == null)
        {
            throw new IllegalArgumentException("Evento não existe.");
        }

        this.id = id;
        this.participanteNome = participanteNome;
        this.participanteCpf = participanteCpf;
        this.evento = evento;
    }

    // métodos abstratos que serão obrigatórios nas classes filhas
    public abstract BigDecimal calcularPreco();
    public abstract boolean permiteEntradaAntecipada();

    // getters
    public String getId()
    {
        return id;
    }

    public String getParticipanteNome()
    {
        return participanteNome;
    }

    public String getParticipanteCpf()
    {
        return participanteCpf;
    }

    public Evento getEvento()
    {
        return evento;
    }
}