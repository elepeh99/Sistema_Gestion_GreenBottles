/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Logica;

import java.time.LocalDate;

/**
 *
 * @author miguel
 */
public class Control_Calidad {
    
    private int id;
    private LocalDate fecha;
    private String resultado;
    private String observaciones;
    
    private static int contadorId = 1;

    public Control_Calidad(String resultado, String observaciones) {
        this.id = contadorId++;
        this.fecha = LocalDate.now(); // AGREGA FECHAS AUTOMATICAMNTE
        this.resultado = resultado;
        this.observaciones = observaciones;
    }

        public int getId() {
            return id;
        }

        public LocalDate getFecha() {
            return fecha;
        }

        public String getResultado() {
            return resultado;
        }

        public String getObservaciones() {
            return observaciones;
        }
        
        public void setResultado(String resultado) {
        this.resultado = resultado;
    }

    public void setObservaciones(String observaciones) {
        this.observaciones = observaciones;
    }
    
    }   

