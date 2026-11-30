/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.unida.polimorfismopractica;

/**
 *
 * @author pintos
 */
public class Polimorfismopractica {

    public static void main(String[] args) {
        obrero[] obr = new obrero[2];
        
        obr[0] = new SalarioObreroPorHora("Jesus", "Pintos", 21, /*horas trabajadas*/12, /*sueldo por hora*/107.00);
        obr[1] = new SalarioObreroFijo("Jesus","Pintos", 21, /*sueldo fijo*/3500000.00);
        /**/
        
        for (obrero br : obr){
            System.out.println("Obreros:" + "\nNombre:" + br.getNombre() + "\nApellido"+ br.getApellido() + "\nEdad: " +br.getEdad() + "Sueldo: " + br.CalcularSueldo());
        }
        
    }
}
