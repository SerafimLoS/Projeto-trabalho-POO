import java.io.IOException;
import java.nio.file.*;
import java.util.*;
import java.util.stream.Collectors;

public class main {

    public static void main(String[] args) throws IOException {

        Scanner sc = new Scanner(System.in);

        Path pasta = Paths.get("dadosTrabalho2");
        Path estadosTxt = pasta.resolve("estados.txt");

        
        Map<String, String> clubeEstado = CarregarDados.lerEstados(estadosTxt);

        
        Map<String, Clube> clubes = new HashMap<>();
        Map<String, Estado> estados = new HashMap<>();

        
        System.out.println("Deseja analisar um ano específico? Digite o ano (ex: 2003) ou 'todos' para agregar todos os anos:");
        String entrada = sc.nextLine().trim();

        if (entrada.equalsIgnoreCase("todos")) {

            CarregarDados.lerTodosArquivos(pasta, clubes, estados, clubeEstado);

            System.out.println("\nTOP CLUBES POR GOLS (TODOS OS ANOS):");
            imprimirTopGols(new ArrayList<>(clubes.values()), 10);

        } else {

            String ano = entrada;
            Path arquivoAno = pasta.resolve(ano + ".txt");

            if (!Files.exists(arquivoAno)) {
                System.out.println("Arquivo do ano " + ano + " não encontrado.");
                System.out.println("Carregando todos os anos automaticamente...");
                CarregarDados.lerTodosArquivos(pasta, clubes, estados, clubeEstado);

            } else {

                CarregarDados.lerArquivoUnico(arquivoAno, clubes, estados, clubeEstado);

            }

            System.out.println("\nTOP CLUBES POR GOLS (ANO SELECIONADO):");
            imprimirTopGols(new ArrayList<>(clubes.values()), 20);
        }

        if (clubes.isEmpty()) {
            CarregarDados.lerTodosArquivos(pasta, clubes, estados, clubeEstado);
        }

       
        System.out.println("\n=== CLUBES POR TÍTULOS (desempate vice, 3º) ===");
        List<Ranking> clubesRank = clubes.values().stream().map(c -> (Ranking) c).collect(Collectors.toList());
        SortUtils.sortAndPrint(clubesRank, new CompararMedalha(), 30);

        
        System.out.println("\n=== CLUBES POR PONTUAÇÃO (9/4/1) ===");
        SortUtils.sortAndPrint(clubesRank, new CompararValor(9, 4, 1), 30);

        
        System.out.println("\n=== ESTADOS POR GOLS ===");
        imprimirTopEstadosGols(estados, 20);

        System.out.println("\n=== ESTADOS POR TÍTULOS ===");
        List<Ranking> estadosRank = estados.values().stream().map(e -> (Ranking) e).collect(Collectors.toList());
        SortUtils.sortAndPrint(estadosRank, new CompararMedalha(), 30);

        System.out.println("\n=== ESTADOS POR PONTUAÇÃO (9/4/1) ===");
        SortUtils.sortAndPrint(estadosRank, new CompararValor(9, 4, 1), 30);

        System.out.println("\nFim da análise.");
        sc.close();
    }



    private static void imprimirTopGols(List<Clube> clubes, int limite) {
        clubes.sort((a, b) -> Integer.compare(b.getGoals(), a.getGoals()));

        for (int i = 0; i < Math.min(limite, clubes.size()); i++) {
            Clube c = clubes.get(i);
            System.out.println((i + 1) + ". " + c.getName() + " - gols: " + c.getGoals());
        }
    }

    private static void imprimirTopEstadosGols(Map<String, Estado> estados, int limite) {
        List<Estado> lista = new ArrayList<>(estados.values());

        lista.sort((a, b) -> Integer.compare(b.getGoals(), a.getGoals()));

        for (int i = 0; i < Math.min(limite, lista.size()); i++) {
            System.out.println((i + 1) + ". " + lista.get(i).getName() + " - gols: " + lista.get(i).getGoals());
        }
    }
}
