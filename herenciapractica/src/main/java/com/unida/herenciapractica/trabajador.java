/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.unida.herenciapractica;

/**
 *
 * @author pintos
 */
public class trabajador extends persona{
    private String puesto;
    private double salario;
    private String jefe;
    private String horario;

    public trabajador(String puesto, double salario, String jefe, String horario, String nombre, String apellido, String edad, String cedula) {
        super(nombre, apellido, edad, cedula);
        this.puesto = puesto;
        this.salario = salario;
        this.jefe = jefe;
        this.horario = horario;
    }
    
    @Override
    public String toString(){
        return super.toString() + "\nPuesto: " + puesto + "\nSalario: " + salario + "\nJefe: " + jefe + "\nHorario: " + horario;
    }
    
}
