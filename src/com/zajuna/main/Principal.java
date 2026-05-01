package com.zajuna.main;

import com.zajuna.models.Usuario;
import com.zajuna.dao.UsuarioDAO;

public class Principal {
    
    // Este es el motor de arranque del programa
    public static void main(String[] args) {
        
        System.out.println("Iniciando prueba de conexión...");
        
        // 1. Creamos un usuario de prueba (Llenamos el tupper)
        Usuario prueba = new Usuario(0, "Valentina Noreña", "valen@sena.edu.co", "CC", "1000200", "miclave123", true);
        
        // 2. Llamamos al ayudante
        UsuarioDAO ayudante = new UsuarioDAO();
        
        // 3. Le pedimos que lo registre en la base de datos
        if (ayudante.registrar(prueba)) {
            System.out.println("¡ÉXITO TOTAL! El usuario ya está guardado en tu MySQL.");
        } else {
            System.out.println("Algo falló al intentar guardar el usuario.");
        }
    }
}