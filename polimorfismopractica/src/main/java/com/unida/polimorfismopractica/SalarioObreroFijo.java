/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.unida.polimorfismopractica;

/**
 *
 * @author pintos
 */
public class SalarioObreroFijo extends obrero {
    private double sueldominimo;
    
    public SalarioObreroFijo(String nombre, String apellido, int edad, double sueldominimo){
        super(nombre, apellido, edad);
        this.sueldominimo = sueldominimo;
    }
    
    

    @Override
    public double CalcularSueldo() {
        return sueldominimo;
    }
   
}
