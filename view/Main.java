package view;

import controller.DistroController;

public class Main {
    public static void main(String[] args) {
        DistroController distroController = new DistroController();
        
        System.out.println("=== IDENTIFICADOR DE DISTRIBUIÇÃO LINUX ===");
        distroController.exibeDistro();
    }
}