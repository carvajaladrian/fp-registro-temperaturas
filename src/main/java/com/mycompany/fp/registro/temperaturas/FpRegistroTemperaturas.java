/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.fp.registro.temperaturas;

/**
 *
 * @author DELL
 */
public class FpRegistroTemperaturas {

    public static void main(String[] args) {
        String[] ciudades = {"Quito", "Cuenca"};
        String[] dias = {"Lunes", "Martes", "Miércoles", "Jueves", "Viernes", "Sábado", "Domingo"};
        int[] semanas = {1, 2};
        
        double[][][] temperaturas = {
            {   // Quito
                //(semana 1 y semana 2)
                {10.90, 12}, // Lunes
                {12, 14}, // Martes
                {14, 13}, // Miércoles
                {16, 12}, // Jueves
                {16.96, 14}, // Viernes
                {15, 13}, // Sábado
                {13, 12}  // Domingo
            },
            {   // Cuenca
                //(semana 1 y semana 2)
                {18.23, 20}, // Lunes
                {19, 18}, // Martes
                {15, 13}, // Miércoles
                {18, 16}, // Jueves
                {19, 18}, // Viernes
                {18, 19}, // Sábado
                {21, 27}  // Domingo
            }
        };
        // Calcular promedios
        for (int i = 0; i < ciudades.length; i++) { // Para cada ciudad
            System.out.println("\nCiudad: " + ciudades[i]);
            for (int s = 0; s < semanas.length; s++) { // Para cada semana
                double suma = 0;

                for (int d = 0; d < dias.length; d++) { // Para cada día
                    suma += temperaturas[i][d][s];
                }
                double promedio = suma/dias.length;
                System.out.printf("  Semana "+semanas[s]+" promedio: %.2f Centigrados \n",promedio);
            }
        }
    }
}
