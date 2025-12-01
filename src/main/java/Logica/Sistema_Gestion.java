/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Logica;

import java.util.ArrayList;

/**
 *
 * @author miguel
 */
public class Sistema_Gestion {
    
    public static ArrayList<Usuario> usuarios = new ArrayList<>();      //LISTAS QUE SIMULAN UNA BASE DE DATOS 
    public static ArrayList<Produccion> ordenes = new ArrayList<>(); // ES STATIC PARA QUE LOS DATOS SE MANTENGAN MIENTRAS EL SISTEMA ESTE FUNCIONANDO
     
    // CREAMOS DATOS Y UNA ORDEN PARA PROBAR
    static {
        usuarios.add(new Usuario("admin", "1234", "ADMIN"));
        usuarios.add(new Usuario("operador", "1234", "OPERADOR"));
        
        ordenes.add(new Produccion("Botella Vidrio 1L", 500));
    }
    
    public static boolean registrarUsuario(String user, String pass, String rol) {
        
        for (Usuario u : usuarios) {
            if (u.getUsername().equalsIgnoreCase(user)) return false;
        }
        usuarios.add(new Usuario(user, pass, rol));
        return true;
    }
    
    public static Usuario validarLogin(String user, String pass) {
        for (Usuario u : usuarios) {
            if (u.getUsername().equals(user) && u.getPassword().equals(pass)) {
                return u; 
            }
        }
        return null; 
    }
    
    public static void agregarOrden(String tipo, int cantidad) {       
        ordenes.add(new Produccion(tipo, cantidad));
    }
    
    public static Produccion buscarOrdenPorID(int id) {
        for (Produccion orden : ordenes) {
            if (orden.getId() == id) {
                return orden;
            }
        }
        return null;
    }
    
    public static int contarOrdenesTotal() { return ordenes.size(); }
    
    public static int contarOrdenesPorEstado(String estado) {
        int contador = 0;
        for (Produccion o : ordenes) {
            if (o.getEstado().equalsIgnoreCase(estado)) contador++;
        }
        return contador;
    }
    
    
    public static ArrayList<Produccion> filtrarPorEstado(String estado) {
        ArrayList<Produccion> listaFiltrada = new ArrayList<>();
        for (Produccion o : ordenes) {
            if (o.getEstado().equalsIgnoreCase(estado)) {
                listaFiltrada.add(o);
            }
        }
        return listaFiltrada;
    }
    // ESTADISTICAS PARA EL RESUMEN GENERAL
    public static java.util.Map<String, Object> obtenerEstadisticas() {
        java.util.Map<String, Object> stats = new java.util.HashMap<>();       //USAMOS MAP PARA DEVOLVER MULTIPLES VALORES CON NOMBRE
        
        long total = ordenes.size();                                
        stats.put("totalOrdenes", total);
        
        
        long pendientes = 0;
        long finalizadas = 0;
        
        for(Produccion p : ordenes) {
            if(p.getEstado().equalsIgnoreCase("Pendiente")) pendientes++;
            if(p.getEstado().equalsIgnoreCase("Finalizada")) finalizadas++;
        }
        
        stats.put("pendientes", pendientes);
        stats.put("finalizadas", finalizadas);
        
        // PARA SUBIR LA BARRA DE PROGRESO
        int porcentaje = (total > 0) ? (int)(((double)finalizadas / total) * 100) : 0;   //PROMEDIO 
        stats.put("porcentajeProgreso", porcentaje);
        
        return stats;
    }
    
    public static boolean eliminarOrden(int id) {
        return ordenes.removeIf(o -> o.getId() == id);
    }
}
