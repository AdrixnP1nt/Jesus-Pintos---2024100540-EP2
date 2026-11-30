/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.unida.herenciapractica;

/**
 *
 * @author pintos
 */
public class persona {
    protected String nombre;
    protected String apellido;
    protected String edad;
    protected String cedula;
    
    public persona(){
        this.nombre = "NULL";
        this.apellido = "NULL";
        this.edad = "NULL";
        this.cedula = "NULL";
    }

    public persona(String nombre, String apellido, String edad, String cedula) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.edad = edad;
        this.cedula = cedula;
    }
    
    @Override
    public String toString(){
        return "Nombre: " + nombre + "\nApellido: " + "\nEdad: " + edad + "\nCedula: " + cedula;
    }
}
