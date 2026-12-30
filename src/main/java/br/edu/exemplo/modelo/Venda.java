package br.edu.exemplo.modelo;

import java.time.LocalDateTime;
import java.util.List;
import java.util.HashSet;
import java.util.Set;

public class Venda 
{
    private final String id;
    private final String comprador;
    private final LocalDateTime dataHora;
    private final Evento evento;
    private final List<Ingresso> ingressos;

    public Venda(String id, String comprador, LocalDateTime dataHora,
                 Evento evento, List<Ingresso> ingressos)
    {
        // Caso a id estiver vazia ou com espaços em branco, chama a exceção
        if (id == null || id.isBlank())
        {
            throw new IllegalArgumentException("ID inválida");
        }

        // Caso o comprador estiver vazio ou com espaços em branco, chama a exceção
        if (comprador == null || comprador.isBlank())
        {
            throw new IllegalArgumentException("Comprador inválido");
        }

        // Caso a data e hora forem nulas, chama a exceção
        if (dataHora == null)
        {
            throw new IllegalArgumentException("Data e hora inválidas");
        }

        // Caso o evento for nulo, chama a exceção
        if (evento == null)
        {
            throw new IllegalArgumentException("Evento inválido");
        }

        // Caso a lista de ingressos for nula ou estiver vazia, chama a exceção
        if (ingressos == null || ingressos.isEmpty())
        {
            throw new IllegalArgumentException("Lista de ingressos inválida");
        }
        this.id = id;
        this.comprador = comprador;
        this.dataHora = dataHora;
        this.evento = evento; 
        this.ingressos = List.copyOf(ingressos);

        // Conjunto (Set) com os CPFs que já apareceram NESTA venda.
        // Um Set não guarda valores repetidos.
        // Ele é criado antes do for para "lembrar" os CPFs das voltas anteriores,
        // e existe só dentro do construtor: cada venda começa com um conjunto vazio,
        // por isso o mesmo CPF pode aparecer em vendas diferentes.
        Set<String> cpfs = new HashSet<>();

        // Percorre a lista recebida, um ingresso por vez.
        // A validação acontece antes de a venda existir: se qualquer ingresso
        // falhar, a exceção interrompe o construtor e nenhuma venda é criada.
        for (Ingresso ingresso : ingressos)
        {
            // Todo ingresso deve ser do mesmo evento da venda.
            // O != compara se são o MESMO objeto na memória, e não se os dados
            // são iguais. Funciona desde que exista um único objeto por evento.
            if (ingresso.getEvento() != evento)
            {
                throw new IllegalArgumentException("Ingresso de outro evento");
            }

            // O CPF não pode se repetir dentro da mesma venda.
            // add() tenta guardar o CPF e devolve:
            // true se era novo e foi guardado
            // false se já estava no conjunto, ou seja, é repetido
            // O ! inverte o resultado: entra no if quando o add devolve false.
            if (!cpfs.add(ingresso.getParticipanteCpf()))
            {
                throw new IllegalArgumentException("CPF repetido na venda");
            }
        }
    }
    
    // getters
    public String getId() 
    {
        return id;
    }

    public String getComprador() {
        return comprador;
    }

    public LocalDateTime getDataHora() {
        return dataHora;
    }

    public Evento getEvento() {
        return evento;
    }

    public List<Ingresso> getIngressos() {
        return ingressos;
    }
}

