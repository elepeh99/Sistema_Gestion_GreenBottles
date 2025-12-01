/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Logica;

/**
 *
 * @author invitado_laserena
 */
public class Usuario {
    private String username;
    private String password;          // VARIABLES PARA ALMACENAR NOMBRE, CONTRASEÑA Y ROL DE USUARIOS
    private String rol;
    
    public Usuario(String username, String password, String rol) {
        this.username = username;
        this.password = password;             // CONSTRUCTOR, ASIGNA NOMBRE, CONTRASEÑA Y ROL RECIBIDOS
        this.rol = rol;
    }   

    // GETTERS
    public String getUsername() {             //DEVUELVE NOMBRE DE USUARIO
        return username;
    }

    public String getPassword() {             //DEVUELDE CONTRASEÑA
        return password;
    }

    public String getRol() {                   //DEVUELVE EL ROL DEL USUARIO
        return rol;
    }
    
}
