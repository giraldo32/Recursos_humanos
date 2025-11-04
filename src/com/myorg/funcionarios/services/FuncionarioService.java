package com.myorg.funcionarios.services;

import com.myorg.funcionarios.models.Funcionario;
import com.myorg.funcionarios.repositories.FuncionarioRepository;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class FuncionarioService {
    private FuncionarioRepository repository;

    public FuncionarioService() {
        this.repository = new FuncionarioRepository();
    }

    public List<Funcionario> listarFuncionarios() {
        try {
            return repository.listar();
        } catch (SQLException e) {
            System.err.println("✗ Error en listarFuncionarios: " + e.getMessage());
            e.printStackTrace();
            return new ArrayList<>();
        }
    }

    public void crearFuncionario(Funcionario funcionario) {
        try {
            repository.crear(funcionario);
        } catch (SQLException e) {
            System.err.println("✗ Error en crearFuncionario: " + e.getMessage());
            e.printStackTrace();
            throw new RuntimeException("Error al crear funcionario", e);
        }
    }

    public Funcionario obtenerFuncionarioPorId(int id) {
        try {
            return repository.obtenerPorId(id);
        } catch (SQLException e) {
            System.err.println("✗ Error en obtenerFuncionarioPorId: " + e.getMessage());
            e.printStackTrace();
            return null;
        }
    }

    public void editarFuncionario(Funcionario funcionario) {
        try {
            repository.editar(funcionario);
        } catch (SQLException e) {
            System.err.println("✗ Error en editarFuncionario: " + e.getMessage());
            e.printStackTrace();
            throw new RuntimeException("Error al editar funcionario", e);
        }
    }

    public boolean eliminarFuncionario(int id) {
        try {
            return repository.eliminar(id);
        } catch (SQLException e) {
            System.err.println("✗ Error en eliminarFuncionario: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }
}