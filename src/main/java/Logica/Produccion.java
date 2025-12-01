/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Logica;

import java.time.LocalDate;
import java.util.ArrayList;

/**
 *
 * @author miguel
 */
public class Produccion {
                                              // ATRIBUTOS PRIVADOS
    private int id;
    private String tipoBotella;
    private int cantidad;
    private LocalDate fecha;
    private String estado;
    
    private ArrayList<Control_Calidad> controles;          // Una Orden TIENE UNA lista de Controles de Calidad
    
    private static int contadorId = 1;                      // CONTADOR PARA GENERAR LOS ID

    public Produccion(String tipoBotella, int cantidad) {
        this.id = contadorId++;                                    //ASIGNA ID Y AUMENTA EL CONTADOR (++)
        this.tipoBotella = tipoBotella;                            
        this.cantidad = cantidad;
        this.fecha = LocalDate.now();                              //UTILIZA LA FECHA ACTUAL
        this.estado = "Pendiente"; // Estado inicial por defecto
        this.controles = new ArrayList<>();                         //INICIA LA LISTA DE CONTROLES VACIA
    }
    
    // METODOS DE GESTION DE LA ORDEN
    public void agregarControl(Control_Calidad control) {
        this.controles.add(control);                               //AGREGA UN NUEVO CONTROL 
    }

    public int getId() {
        return id;
    }

    public String getTipoBotella() {
        return tipoBotella;
    }

    public int getCantidad() {
        return cantidad;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }
    
    public ArrayList<Control_Calidad> getControles() { 
        return controles; 
    }
    
    public void eliminarControl(int idControl) {
        controles.removeIf(c -> c.getId() == idControl);              //ELIMINA UN CONTROL DE LA LISTA
    }
    
    public Control_Calidad buscarControlPorId(int idControl) {
        for (Control_Calidad cc : controles) {                        //BUSCA UN CONTROL POR SU ID
            if (cc.getId() == idControl) {
                return cc;
            }
        }
        return null;
    }
}
