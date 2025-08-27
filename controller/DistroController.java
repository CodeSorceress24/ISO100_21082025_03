package controller;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class DistroController {
    
    // Método privado para identificar o sistema operacional
    private String os() {
        String osName = System.getProperty("os.name").toLowerCase();
        if (osName.contains("win")) {
            return "Windows";
        } else if (osName.contains("nix") || osName.contains("nux") || osName.contains("aix")) {
            return "Linux";
        } else if (osName.contains("mac")) {
            return "Mac";
        } else {
            return "Unknown";
        }
    }
    
    // Método para exibir informações da distribuição Linux
    public void exibeDistro() {
        String os = os();
        
        // Verifica se o sistema é Linux
        if (!os.equals("Linux")) {
            System.out.println("Este comando é exclusivo para sistemas Linux.");
            System.out.println("Sistema operacional detectado: " + System.getProperty("os.name"));
            return;
        }
        
        try {
            // Executa o comando para obter informações da distribuição
            Process process = Runtime.getRuntime().exec("cat /etc/os-release");
            BufferedReader reader = new BufferedReader(new InputStreamReader(process.getInputStream()));
            
            String linha;
            String nomeDistro = "Não identificado";
            String versaoDistro = "Não identificada";
            
            System.out.println("=== INFORMAÇÕES DA DISTRIBUIÇÃO LINUX ===");
            
            // Processa a saída do comando
            while ((linha = reader.readLine()) != null) {
                if (linha.startsWith("PRETTY_NAME=")) {
                    nomeDistro = linha.split("=")[1].replace("\"", "");
                } else if (linha.startsWith("VERSION_ID=")) {
                    versaoDistro = linha.split("=")[1].replace("\"", "");
                }
                // Exibe todas as informações do arquivo (opcional)
                System.out.println(linha);
            }
            
            // Exibe as informações resumidas
            System.out.println("\n=== RESUMO ===");
            System.out.println("Distribuição: " + nomeDistro);
            System.out.println("Versão: " + versaoDistro);
            // System.out.println("Kernel: " + System.getProperty("os.name") + " " + System.getProperty("os.version"));
            
            reader.close();
            process.waitFor();
            
        } catch (IOException | InterruptedException e) {
            System.err.println("Erro ao obter informações da distribuição: " + e.getMessage());
        }
    }
}