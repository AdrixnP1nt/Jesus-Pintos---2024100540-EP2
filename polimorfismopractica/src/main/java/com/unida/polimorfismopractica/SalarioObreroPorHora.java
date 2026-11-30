package com.unida.polimorfismopractica;

/**
 *
 * @author pintos
 */
public class SalarioObreroPorHora extends obrero {
    private int horasTrabajadas;
    private double salarioPorHora;

    public SalarioObreroPorHora(String nombre, String apellido, int edad, int horasTrabajadas, double salarioPorHora) {
        super(nombre, apellido, edad);
        this.horasTrabajadas = horasTrabajadas;
        this.salarioPorHora = salarioPorHora;
    }
    
    @Override
    public double CalcularSueldo(){
        return horasTrabajadas * salarioPorHora;
    }

     
}
