/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author maria
 */
public class Reglas {

    private int totalCasillas = 68;
    //0 = rojo - 1 = amarillo - 2 = azul - 3 = verde
    private int[] salida = new int[]{38, 4, 21, 55};
    //Se maneja la ubicacion con los indices de las casillas según sus coordenadas
    private int[] entrada = new int[]{33, 67, 16, 50};

    //Indica el total de las casillas
    public int getTotalCasillas() {
        return totalCasillas;
    }

    //Método que indica la condicion para salir segun el dado
    public boolean salir(int dado) {
        return dado == 5;
    }

    //Método que indica el indice de salida según el color de la ficha
    //0 = rojo - 1 = amarillo - 2 = azul - 3 = verde
    public int salidaId(int colorId) {
        return salida[colorId];
    }
    //0 = rojo - 1 = amarillo - 2 = azul - 3 = verde

    public boolean entradaWin(int colorId, int indiceRecorrido) {
        return indiceRecorrido == entrada[colorId];
    }

    //Crear el recorrido de las fichas y método que ayuda a las fichas a ingresar al camino a win
    //Parametros del método avanzar son: indice y valorDado
    //Indice = casillas del tablero
    public int avanzar(int indice, int valorDado) {
        int i;
        //1-6
        if (valorDado > 0) {
            for (i = 0; i < valorDado; i++) {
                indice++;
            }
            if (indice == totalCasillas) {
                indice = 0;
            }

        }
        return indice;
    }
//Entrar al recorrido de meta
    public boolean posicionFichaEntrada(int colorId, int indice, int valorDado) {
        int i;
        //if 1
        if (valorDado > 0) {
            for (i = 1; i <= valorDado; i++) {
                indice++;
                if (valorDado >= totalCasillas) {
                    totalCasillas--;
                }
                if (valorDado == indice) {
                    return true;
                }
            }//fin del for
        }//fin del if
        else {
            //primer if
            if (valorDado < 0) {
                for (i = -1; i >= valorDado; i--) {
                    indice++;
                }//fin del for
                //segundo if
                if (valorDado < totalCasillas) {
                    totalCasillas++;
                }//fin del segundo if
                
                //Tercer if
                if (valorDado == indice) {
                    return true;
                }//fin del tercer if
                
            }//fin del primer if

        }//fin del Else
        return false;
    }//Fin Metodo

}//Fin de la clase
