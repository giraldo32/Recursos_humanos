package com.myorg.funcionarios.views;

import com.myorg.funcionarios.controllers.FuncionarioController;
import com.myorg.funcionarios.models.Funcionario;

import java.util.List;
import java.util.Scanner;

public class FuncionarioView {
    private FuncionarioController funcionarioController;
    private Scanner scanner;

    public FuncionarioView() {
        this.funcionarioController = new FuncionarioController();
        this.scanner = new Scanner(System.in);
    }

    public void showMenu() {
        int option;
        do {
            System.out.println("=== Menu de Funcionarios ===");
            System.out.println("1. Listar Funcionarios");
            System.out.println("2. Crear Funcionario");
            System.out.println("3. Editar Funcionario");
            System.out.println("4. Eliminar Funcionario");
            System.out.println("5. Salir");
            System.out.print("Seleccione una opción: ");
            option = scanner.nextInt();
            scanner.nextLine(); // Limpiar el buffer

            switch (option) {
                case 1:
                    listFuncionarios();
                    break;
                case 2:
                    createFuncionario();
                    break;
                case 3:
                    editFuncionario();
                    break;
                case 4:
                    deleteFuncionario();
                    break;
                case 5:
                    System.out.println("Saliendo...");
                    break;
                default:
                    System.out.println("Opción no válida. Intente de nuevo.");
            }
        } while (option != 5);
    }

    private void listFuncionarios() {
        List<Funcionario> funcionarios = funcionarioController.listarFuncionarios();
        for (Funcionario f : funcionarios) {
            System.out.println(f);
        }
    }

    private void createFuncionario() {
        System.out.print("Ingrese tipo de documento: ");
        String tipoDocumento = scanner.nextLine();
        System.out.print("Ingrese número de documento: ");
        String numeroDocumento = scanner.nextLine();
        System.out.print("Ingrese nombres: ");
        String nombres = scanner.nextLine();
        System.out.print("Ingrese apellidos: ");
        String apellidos = scanner.nextLine();
        // Capturar otros campos según sea necesario

        Funcionario funcionario = new Funcionario(tipoDocumento, numeroDocumento, nombres, apellidos);
        funcionarioController.crearFuncionario(funcionario);
        System.out.println("Funcionario creado exitosamente.");
    }

    private void editFuncionario() {
        System.out.print("Ingrese ID del funcionario a editar: ");
        int id = scanner.nextInt();
        scanner.nextLine(); // Limpiar el buffer

        Funcionario funcionario = funcionarioController.obtenerFuncionarioPorId(id);
        if (funcionario != null) {
            System.out.print("Ingrese nuevo tipo de documento (actual: " + funcionario.getTipoDocumento() + "): ");
            String tipoDocumento = scanner.nextLine();
            System.out.print("Ingrese nuevo número de documento (actual: " + funcionario.getNumeroDocumento() + "): ");
            String numeroDocumento = scanner.nextLine();
            System.out.print("Ingrese nuevos nombres (actual: " + funcionario.getNombres() + "): ");
            String nombres = scanner.nextLine();
            System.out.print("Ingrese nuevos apellidos (actual: " + funcionario.getApellidos() + "): ");
            String apellidos = scanner.nextLine();
            // Actualizar otros campos según sea necesario

            funcionario.setTipoDocumento(tipoDocumento);
            funcionario.setNumeroDocumento(numeroDocumento);
            funcionario.setNombres(nombres);
            funcionario.setApellidos(apellidos);
            funcionarioController.editarFuncionario(funcionario);
            System.out.println("Funcionario editado exitosamente.");
        } else {
            System.out.println("Funcionario no encontrado.");
        }
    }

    private void deleteFuncionario() {
        System.out.print("Ingrese ID del funcionario a eliminar: ");
        int id = scanner.nextInt();
        scanner.nextLine(); // Limpiar el buffer
        funcionarioController.eliminarFuncionario(id);
        System.out.println("Funcionario eliminado exitosamente.");
    }
}