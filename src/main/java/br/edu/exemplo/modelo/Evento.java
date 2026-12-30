package br.edu.exemplo.modelo;
import java.io.StringBufferInputStream;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

public class Evento
{
    // declaração do atributo de preço do evento
    private final BigDecimal precoBase;
    private final int descontoPromocionalPercentual;
    private final String id;
    private final String titulo;
    private final String descricao;
    private final String local;
    private final LocalDate data;
    private final LocalTime horarioInicio;
    private final int capacidade;
    private final int limitePromocional; 

    public Evento(BigDecimal precoBase, int descontoPromocionalPercentual, 
                  String id, String titulo, String descricao, String local,
                  LocalDate data, LocalTime horarioInicio, int capacidade,
                  int limitePromocional)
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

        // Se a id for nulo ou estiver vazia com espaços em branco, chama a exceção
        if (id == null || id.isBlank())
        {
            throw new IllegalArgumentException("ID inválida");
        }

        // Se o título for nulo ou estiver vazio com espaços em branco, chama a exceção
        if (titulo == null || titulo.isBlank())
        {
            throw new IllegalArgumentException("Título inválido");
        }

        // Se a descrição for nula ou estiver vazia com espaços em branco, chama a exceção
        if (descricao == null || descricao.isBlank())
        {
            throw new IllegalArgumentException("Descrição inválida");
        }

        // Se o local for nulo ou estiver vazio com espaços em branco, chama a exceção
        if (local == null || local.isBlank())
        {
            throw new IllegalArgumentException("Local inválido");
        }

        // Se a data for nula ou estiver vazia com espaços em branco, chama a exceção
        if (data == null)
        {
            throw new IllegalArgumentException("Data inválida");
        }

        // Se o horário de início for nulo ou estiver vazio com espaços em branco, chama a exceção
        if (horarioInicio == null)
        {
            throw new IllegalArgumentException("Horário de início inválido");
        }

        // Se a capacidade for menor ou igual a zero, chama a exceção
        if (capacidade <= 0)
        {
            throw new IllegalArgumentException("Capacidade inválida");
        }

        // Se o limite promocional for menor negativo ou maior que a capacidade, chama a exceção
        if (limitePromocional < 0 || limitePromocional > capacidade)
        {
            throw new IllegalArgumentException("Limite promocional inválido");
        }

        this.precoBase = precoBase;
        this.descontoPromocionalPercentual = descontoPromocionalPercentual;
        this.id = id;
        this.titulo = titulo;
        this.descricao = descricao;
        this.local = local;
        this.data = data;
        this.horarioInicio = horarioInicio;
        this.capacidade = capacidade;
        this.limitePromocional = limitePromocional;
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

    public String getId() 
    {
        return id;
    }

    public String getTitulo() 
    {
        return titulo;
    }

    public String getDescricao() 
    {
        return descricao;
    }

    public String getLocal() 
    {
        return local;
    }

    public LocalDate getData() 
    {
        return data;
    }

    public LocalTime getHorarioInicio() 
    {
        return horarioInicio;
    }

    public int getCapacidade() 
    {
        return capacidade;
    }

    public int getLimitePromocional() 
    {
        return limitePromocional;
    }

    // Informa se o evento já passou em relação à data e hora de referência.
    // A referência vem de fora: na carga do CSV é a data da venda;
    // na tela, é o momento atual.
    public boolean isPassado(LocalDateTime referencia)
    {
        // junta a data e o horário do evento em um único instante
        LocalDateTime inicio = getData().atTime(getHorarioInicio());

        // "não é anterior" inclui o instante exato do início,
        // então às 19:00 em ponto o evento já é considerado passado
        if (!referencia.isBefore(inicio))
        {
            return true;
        }
        return false;
    }
}