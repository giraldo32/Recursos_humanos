package com.myorg.funcionarios.repositories;

import com.myorg.funcionarios.models.Funcionario;
import com.myorg.util.DBUtil;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class FuncionarioRepository {
    
    // Listar todos los funcionarios
    public List<Funcionario> listar() throws SQLException {
        List<Funcionario> funcionarios = new ArrayList<>();
        String sql = "SELECT id, tipo_documento_id, numero_documento, nombres, apellidos, " +
                    "estado_civil_id, sexo, direccion, telefono, email, fecha_nacimiento " +
                    "FROM funcionarios ORDER BY id";
        
        try (Connection conn = DBUtil.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                Funcionario f = new Funcionario();
                f.setId(rs.getInt("id"));
                f.setTipo_documento_id(rs.getInt("tipo_documento_id"));
                f.setNumero_documento(rs.getString("numero_documento"));
                f.setNombres(rs.getString("nombres"));
                f.setApellidos(rs.getString("apellidos"));
                f.setEstado_civil_id(rs.getInt("estado_civil_id"));
                f.setSexo(rs.getString("sexo"));
                f.setDireccion(rs.getString("direccion"));
                f.setTelefono(rs.getString("telefono"));
                f.setEmail(rs.getString("email"));
                
                Date fecha = rs.getDate("fecha_nacimiento");
                if (fecha != null) {
                    f.setFecha_nacimiento(fecha.toLocalDate());
                }
                
                funcionarios.add(f);
            }
            
            System.out.println("✓ " + funcionarios.size() + " funcionarios cargados desde PostgreSQL");
        }
        
        return funcionarios;
    }
    
    // Obtener funcionario por ID
    public Funcionario obtenerPorId(int id) throws SQLException {
        String sql = "SELECT id, tipo_documento_id, numero_documento, nombres, apellidos, " +
                    "estado_civil_id, sexo, direccion, telefono, email, fecha_nacimiento " +
                    "FROM funcionarios WHERE id = ?";
        
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, id);
            
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    Funcionario f = new Funcionario();
                    f.setId(rs.getInt("id"));
                    f.setTipo_documento_id(rs.getInt("tipo_documento_id"));
                    f.setNumero_documento(rs.getString("numero_documento"));
                    f.setNombres(rs.getString("nombres"));
                    f.setApellidos(rs.getString("apellidos"));
                    f.setEstado_civil_id(rs.getInt("estado_civil_id"));
                    f.setSexo(rs.getString("sexo"));
                    f.setDireccion(rs.getString("direccion"));
                    f.setTelefono(rs.getString("telefono"));
                    f.setEmail(rs.getString("email"));
                    
                    Date fecha = rs.getDate("fecha_nacimiento");
                    if (fecha != null) {
                        f.setFecha_nacimiento(fecha.toLocalDate());
                    }
                    
                    System.out.println("✓ Funcionario ID " + id + " encontrado");
                    return f;
                }
            }
        }
        
        System.out.println("⚠ Funcionario ID " + id + " no encontrado");
        return null;
    }
    
    // Crear nuevo funcionario
    public void crear(Funcionario funcionario) throws SQLException {
        String sql = "INSERT INTO funcionarios (tipo_documento_id, numero_documento, nombres, apellidos, " +
                    "estado_civil_id, sexo, direccion, telefono, email, fecha_nacimiento) " +
                    "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?) RETURNING id";
        
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, funcionario.getTipo_documento_id());
            pstmt.setString(2, funcionario.getNumero_documento());
            pstmt.setString(3, funcionario.getNombres());
            pstmt.setString(4, funcionario.getApellidos());
            pstmt.setInt(5, funcionario.getEstado_civil_id());
            pstmt.setString(6, funcionario.getSexo());
            pstmt.setString(7, funcionario.getDireccion());
            pstmt.setString(8, funcionario.getTelefono());
            pstmt.setString(9, funcionario.getEmail());
            
            if (funcionario.getFecha_nacimiento() != null) {
                pstmt.setDate(10, Date.valueOf(funcionario.getFecha_nacimiento()));
            } else {
                pstmt.setNull(10, Types.DATE);
            }
            
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    funcionario.setId(rs.getInt("id"));
                    System.out.println("✓ Funcionario creado con ID: " + funcionario.getId());
                }
            }
        }
    }
    
    // Actualizar funcionario
    public void editar(Funcionario funcionario) throws SQLException {
        String sql = "UPDATE funcionarios SET " +
                    "tipo_documento_id = ?, numero_documento = ?, nombres = ?, apellidos = ?, " +
                    "estado_civil_id = ?, sexo = ?, direccion = ?, telefono = ?, email = ?, " +
                    "fecha_nacimiento = ? " +
                    "WHERE id = ?";
        
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, funcionario.getTipo_documento_id());
            pstmt.setString(2, funcionario.getNumero_documento());
            pstmt.setString(3, funcionario.getNombres());
            pstmt.setString(4, funcionario.getApellidos());
            pstmt.setInt(5, funcionario.getEstado_civil_id());
            pstmt.setString(6, funcionario.getSexo());
            pstmt.setString(7, funcionario.getDireccion());
            pstmt.setString(8, funcionario.getTelefono());
            pstmt.setString(9, funcionario.getEmail());
            
            if (funcionario.getFecha_nacimiento() != null) {
                pstmt.setDate(10, Date.valueOf(funcionario.getFecha_nacimiento()));
            } else {
                pstmt.setNull(10, Types.DATE);
            }
            
            pstmt.setInt(11, funcionario.getId());
            
            int rowsAffected = pstmt.executeUpdate();
            if (rowsAffected > 0) {
                System.out.println("✓ Funcionario ID " + funcionario.getId() + " actualizado");
            }
        }
    }
    
    // Eliminar funcionario
    public boolean eliminar(int id) throws SQLException {
        String sql = "DELETE FROM funcionarios WHERE id = ?";
        
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, id);
            
            int rowsAffected = pstmt.executeUpdate();
            if (rowsAffected > 0) {
                System.out.println("✓ Funcionario ID " + id + " eliminado");
                return true;
            } else {
                System.out.println("⚠ No se encontró el funcionario ID " + id);
                return false;
            }
        }
    }
}