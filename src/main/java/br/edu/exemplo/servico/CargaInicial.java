package br.edu.exemplo.servico;

import br.edu.exemplo.dados.LeitorDadosCsv;
import br.edu.exemplo.dados.LeitorDadosCsv.EventoCsv;
import br.edu.exemplo.dados.LeitorDadosCsv.ModalidadeEventoCsv;
import br.edu.exemplo.modelo.Evento;
import java.io.IOException;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.ArrayList;

public class CargaInicial 
{
    // Assinatura do método:
    // - public: pode ser chamado de fora do pacote (pela tela Vaadin ou por testes).
    // - List<Evento>: devolve uma lista pronta com objetos de domínio Evento já validados.
    // - Path diretorioCsv: recebe o caminho da pasta onde estão os arquivos CSV (ex.: Path.of("dados")).
    // - throws IOException: avisa quem chamar o método que pode ocorrer erro de leitura de arquivo no disco.
    public List<Evento> carregarEventos(Path diretorioCsv) throws IOException
    {
        // 1. diretorioCsv.resolve("eventos.csv") junta o caminho da pasta com o nome do arquivo (ex.: "dados/eventos.csv").
        // 2. LeitorDadosCsv.lerEventos(...) abre o arquivo, pula o cabeçalho, separa as colunas por ";" e converte cada linha num record EventoCsv.
        // 3. O resultado fica guardado na lista temporária eventosCsv.
        List<EventoCsv> eventosCsv = LeitorDadosCsv.lerEventos(diretorioCsv.resolve("eventos.csv"));

        // Faz o mesmo processo acima para o arquivo "modalidades_evento.csv",
        // devolvendo uma lista temporária com os registros de desconto e cota de cada evento.
        List<ModalidadeEventoCsv> modalidadesCsv = LeitorDadosCsv.lerModalidades(diretorioCsv.resolve("modalidades_evento.csv"));

        // Cria uma tabela de busca rápida (dicionário chave -> valor) na memória:
        // - Chave (String): o ID do evento (ex.: "E001").
        // - Valor (ModalidadeEventoCsv): o objeto com o percentual de desconto e o limite promocional daquele evento.
        // Usar Map evita fazer um "for" dentro de outro "for" (busca em O(1) em vez de varrer a lista inteira toda vez).
        Map<String, ModalidadeEventoCsv> mapaModalidades = new HashMap<>();

        // Percorre um por um todos os registros lidos de modalidades_evento.csv.
        // A variável "m" representa a linha atual do arquivo.
        for (ModalidadeEventoCsv m : modalidadesCsv)
        {
            // m.eventoId() lê o campo eventoId do record (sem "get", pois records em Java usam o próprio nome do campo).
            // mapaModalidades.containsKey(...) verifica se esse ID já foi cadastrado antes no mapa.
            if (mapaModalidades.containsKey(m.eventoId()))
            {
                // Se já existia, o CSV tem duas configurações promocionais para o mesmo evento (dado inconsistente).
                // Lança exceção imediatamente para interromper a carga e avisar qual ID está duplicado.
                throw new IllegalArgumentException("Modalidade duplicada: " + m.eventoId());
            }
            else
            {
                // Se não existia, guarda no mapa associando a chave (ID do evento) ao valor (o registro "m" inteiro).
                mapaModalidades.put(m.eventoId(), m);
            }
        }

        // Cria a lista final vazia que vai armazenar os objetos de domínio Evento prontos e validados.
        List<Evento> eventos = new ArrayList<>();

        // Percorre um por um todos os registros lidos de eventos.csv.
        // A variável "e" representa o evento bruto atual.
        for (EventoCsv e : eventosCsv)
        {
            // Vai direto no mapa buscar a modalidade correspondente ao ID deste evento (e.id()).
            // Se existir, "mod" recebe o ModalidadeEventoCsv; se não existir no arquivo de modalidades, "mod" recebe null.
            ModalidadeEventoCsv mod = mapaModalidades.get(e.id());

            // Verifica se o evento ficou sem configuração promocional no CSV de modalidades.
            if (mod == null)
            {
                // Interrompe a carga avisando exatamente qual evento está sem modalidade configurada.
                throw new IllegalArgumentException("Modalidade não encontrada para o evento: " + e.id());
            }

            // Cruza os dados dos dois arquivos ("e" de eventos.csv + "mod" de modalidades_evento.csv)
            // para instanciar o objeto de domínio Evento.
            // Ao chamar "new Evento(...)", todas as regras do construtor são executadas automaticamente
            // (preço não negativo, desconto entre 1 e 99, capacidade > 0, cota entre 0 e capacidade, campos não vazios).
            Evento evento = new Evento(
                e.precoBase(),                       // BigDecimal vindo de eventos.csv
                mod.descontoPromocionalPercentual(), // int vindo de modalidades_evento.csv
                e.id(),                              // String vinda de eventos.csv
                e.titulo(),                          // String vinda de eventos.csv
                e.descricao(),                       // String vinda de eventos.csv
                e.local(),                           // String vinda de eventos.csv
                e.data(),                            // LocalDate vindo de eventos.csv
                e.horarioInicio(),                   // LocalTime vindo de eventos.csv
                e.capacidade(),                      // int vindo de eventos.csv
                mod.limitePromocional()              // int vindo de modalidades_evento.csv
            );

            // Adiciona o objeto Evento já validado na lista final.
            eventos.add(evento);
        }

        // Devolve a lista completa com os eventos carregados e prontos para serem cadastrados no GerenciadorEventos.
        return eventos;
    }
}
