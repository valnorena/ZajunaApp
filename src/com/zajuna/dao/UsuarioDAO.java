package com.zajuna.dao;

import com.zajuna.models.Usuario;
import com.zajuna.config.Conexion;
import java.sql.Connection;
import java.sql.PreparedStatement;

public class UsuarioDAO {
    
    public boolean registrar(Usuario u) {
        // Instrucción SQL exacta para MySQL
        String sql = "INSERT INTO usuarios (nombre_completo, correo, tipo_documento, numero_documento, contrasena, estado_actividad) VALUES (?,?,?,?,?,?)";
        
        try {
            // 1. Pedimos la llave para conectar
            Connection con = Conexion.conectar();
            // 2. Preparamos la instrucción SQL
            PreparedStatement ps = con.prepareStatement(sql);
            
            // 3. Llenamos los signos de interrogación (?) con los datos del usuario
            ps.setString(1, u.getNombre());
            ps.setString(2, u.getCorreo());
            ps.setString(3, u.getTipoDoc());
            ps.setString(4, u.getNumDoc());
            ps.setString(5, u.getClave());
            ps.setBoolean(6, u.isActivo());
            
            // 4. Ejecutamos la orden y guardamos
            ps.executeUpdate();
            
            // Cerramos la conexión
            con.close();
            return true;
            
        } catch (Exception e) {
            System.out.println("ERROR AL GUARDAR EN MYSQL: " + e.getMessage());
            return false;
        }
    }
}