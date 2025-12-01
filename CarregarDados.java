import java.io.BufferedReader;
import java.io.IOException;
import java.nio.file.*;
import java.util.*;

public class CarregarDados {
    public static Map<String, String> lerEstados(Path file) throws IOException {
        Map<String, String> map = new HashMap<>();
        if (!Files.exists(file)) return map;

        try (BufferedReader br = Files.newBufferedReader(file)) {
            String line;
            while ((line = br.readLine()) != null) {
                if (line.trim().isEmpty()) continue;
                String[] parts = line.split("[;,\t]");
                if (parts.length < 2) continue;
                String clube = parts[0].trim();
                String uf = parts[1].trim();
                map.put(clube, uf);
            }
        }
        return map;
    }

    
    public static void lerTodosArquivos(Path pasta,
                                        Map<String, Clube> clubes,
                                        Map<String, Estado> estados,
                                        Map<String, String> clubeEstado) throws IOException {

        if (!Files.isDirectory(pasta)) {
            System.err.println("Pasta não encontrada: " + pasta.toString());
            return;
        }

        
        try (DirectoryStream<Path> stream = Files.newDirectoryStream(pasta, "*.txt")) {
            for (Path arquivo : stream) {
                if (arquivo.getFileName().toString().equalsIgnoreCase("estados.txt")) continue;
                lerArquivoUnico(arquivo, clubes, estados, clubeEstado);
            }
        }
    }

    public static void lerArquivoUnico(Path csvFile,
                                      Map<String, Clube> clubes,
                                      Map<String, Estado> estados,
                                      Map<String, String> clubeEstado) throws IOException {

        try (BufferedReader br = Files.newBufferedReader(csvFile)) {
            String line;
            while ((line = br.readLine()) != null) {
                if (line.trim().isEmpty()) continue;

                
                String firstToken = line.split(",")[0].trim();
                if (!ehInteiro(firstToken)) continue; 

                String[] cols = line.split(",");

                if (cols.length <= 7) continue; 

                int pos = parseInt(cols[0]);
                String clubName = cols[1].trim();
                int goals = parseInt(cols[7]);

                Clube club = clubes.computeIfAbsent(clubName, Clube::new);
                club.addGoals(goals);

                String uf = clubeEstado.get(clubName);
                if (uf != null) {
                    Estado est = estados.computeIfAbsent(uf, Estado::new);
                    est.addGoals(goals);
                }

                if (pos == 1) {
                    club.incrementTitle();
                    if (uf != null) estados.get(uf).incrementTitle();
                } else if (pos == 2) {
                    club.incrementSecond();
                    if (uf != null) estados.get(uf).incrementSecond();
                } else if (pos == 3) {
                    club.incrementThird();
                    if (uf != null) estados.get(uf).incrementThird();
                }
            }
        }
    }

    private static int parseInt(String s) {
        try { return Integer.parseInt(s.trim()); }
        catch (Exception e) { return 0; }
    }

    private static boolean ehInteiro(String s) {
        try { Integer.parseInt(s.trim()); return true; }
        catch (Exception e) { return false; }
    }
}
