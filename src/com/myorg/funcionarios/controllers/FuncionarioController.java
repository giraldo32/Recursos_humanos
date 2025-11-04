package com.myorg.funcionarios.controllers;

import com.myorg.funcionarios.models.Funcionario;
import com.myorg.funcionarios.services.FuncionarioService;

import java.time.LocalDate;
import java.util.List;
import java.util.Scanner;

public class FuncionarioController {
    private FuncionarioService funcionarioService;

    public FuncionarioController() {
        this.funcionarioService = new FuncionarioService();
    }

    public void listarFuncionarios() {
        List<Funcionario> funcionarios = funcionarioService.listarFuncionarios();
        if (funcionarios.isEmpty()) {
            System.out.println("\nNo hay funcionarios registrados.\n");
        } else {
            System.out.println("\n=== Lista de Funcionarios ===");
            for (Funcionario f : funcionarios) {
                System.out.println(f);
            }
            System.out.println();
        }
    }

    public void crearFuncionario(Scanner scanner) {
        try {
            Funcionario funcionario = new Funcionario();
            System.out.print("Ingrese tipo de documento (ID): ");
            funcionario.setTipo_documento_id(scanner.nextInt());
            scanner.nextLine(); // Limpiar el buffer
            System.out.print("Ingrese número de documento: ");
            funcionario.setNumero_documento(scanner.nextLine());
            System.out.print("Ingrese nombres: ");
            funcionario.setNombres(scanner.nextLine());
            System.out.print("Ingrese apellidos: ");
            funcionario.setApellidos(scanner.nextLine());
            System.out.print("Ingrese estado civil (ID): ");
            funcionario.setEstado_civil_id(scanner.nextInt());
            scanner.nextLine(); // Limpiar el buffer
            System.out.print("Ingrese sexo (M/F): ");
            funcionario.setSexo(scanner.nextLine());
            System.out.print("Ingrese dirección: ");
            funcionario.setDireccion(scanner.nextLine());
            System.out.print("Ingrese teléfono: ");
            funcionario.setTelefono(scanner.nextLine());
            System.out.print("Ingrese email: ");
            funcionario.setEmail(scanner.nextLine());
            System.out.print("Ingrese fecha de nacimiento (YYYY-MM-DD): ");
            String fechaStr = scanner.nextLine();
            funcionario.setFecha_nacimiento(LocalDate.parse(fechaStr));

            funcionarioService.crearFuncionario(funcionario);
            System.out.println("\n✓ Funcionario creado exitosamente.\n");
        } catch (Exception e) {
            System.out.println("\n✗ Error al crear el funcionario: " + e.getMessage() + "\n");
        }
    }

    public void editarFuncionario(Scanner scanner) {
        try {
            System.out.print("Ingrese ID del funcionario a editar: ");
            int id = scanner.nextInt();
            scanner.nextLine(); // Limpiar el buffer
            Funcionario funcionario = funcionarioService.obtenerFuncionarioPorId(id);
            if (funcionario != null) {
                System.out.println("Editando: " + funcionario.getNombres() + " " + funcionario.getApellidos());
                System.out.print("Nuevo tipo de documento (ID): ");
                funcionario.setTipo_documento_id(scanner.nextInt());
                scanner.nextLine(); // Limpiar el buffer
                System.out.print("Nuevo número de documento: ");
                funcionario.setNumero_documento(scanner.nextLine());
                System.out.print("Nuevos nombres: ");
                funcionario.setNombres(scanner.nextLine());
                System.out.print("Nuevos apellidos: ");
                funcionario.setApellidos(scanner.nextLine());
                System.out.print("Nuevo estado civil (ID): ");
                funcionario.setEstado_civil_id(scanner.nextInt());
                scanner.nextLine(); // Limpiar el buffer
                System.out.print("Nuevo sexo (M/F): ");
                funcionario.setSexo(scanner.nextLine());
                System.out.print("Nueva dirección: ");
                funcionario.setDireccion(scanner.nextLine());
                System.out.print("Nuevo teléfono: ");
                funcionario.setTelefono(scanner.nextLine());
                System.out.print("Nuevo email: ");
                funcionario.setEmail(scanner.nextLine());
                System.out.print("Nueva fecha de nacimiento (YYYY-MM-DD): ");
                String fechaStr = scanner.nextLine();
                funcionario.setFecha_nacimiento(LocalDate.parse(fechaStr));

                funcionarioService.editarFuncionario(funcionario);
                System.out.println("\n✓ Funcionario editado exitosamente.\n");
            } else {
                System.out.println("\n✗ Funcionario no encontrado.\n");
            }
        } catch (Exception e) {
            System.out.println("\n✗ Error al editar el funcionario: " + e.getMessage() + "\n");
        }
    }

    public void eliminarFuncionario(Scanner scanner) {
        try {
            System.out.print("Ingrese ID del funcionario a eliminar: ");
            int id = scanner.nextInt();
            scanner.nextLine(); // Limpiar el buffer
            boolean eliminado = funcionarioService.eliminarFuncionario(id);
            if (eliminado) {
                System.out.println("\n✓ Funcionario eliminado exitosamente.\n");
            } else {
                System.out.println("\n✗ Funcionario no encontrado.\n");
            }
        } catch (Exception e) {
            System.out.println("\n✗ Error al eliminar el funcionario: " + e.getMessage() + "\n");
        }
    }
}