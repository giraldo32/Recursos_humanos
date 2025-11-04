package com.myorg.funcionarios;

import com.myorg.funcionarios.controllers.FuncionarioController;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        FuncionarioController funcionarioController = new FuncionarioController();
        int option;

        do {
            System.out.println("=== Sistema de Gestión de Funcionarios ===");
            System.out.println("1. Listar Funcionarios");
            System.out.println("2. Crear Funcionario");
            System.out.println("3. Editar Funcionario");
            System.out.println("4. Eliminar Funcionario");
            System.out.println("0. Salir");
            System.out.print("Seleccione una opción: ");
            option = scanner.nextInt();
            scanner.nextLine(); // Limpiar el buffer

            switch (option) {
                case 1:
                    funcionarioController.listarFuncionarios();
                    break;
                case 2:
                    funcionarioController.crearFuncionario(scanner);
                    break;
                case 3:
                    funcionarioController.editarFuncionario(scanner);
                    break;
                case 4:
                    funcionarioController.eliminarFuncionario(scanner);
                    break;
                case 0:
                    System.out.println("Saliendo del sistema...");
                    break;
                default:
                    System.out.println("Opción no válida. Intente de nuevo.");
            }
        } while (option != 0);

        scanner.close();
    }
}