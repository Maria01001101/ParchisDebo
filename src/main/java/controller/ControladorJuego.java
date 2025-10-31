/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Random;
import model.*;
import view.*;

/**
 *
 * @author maria
 */
public class ControladorJuego implements ActionListener {

    //Se llama las clases GUiJuego y sus paneles (Control y Tablero)
    //Atributos tipo Objeto
    private GUIJuego gui;
    private PanelControl panelControl;
    private PanelTablero panelTablero;

    //Atributo tipo objeto - Clases de coordenadas, paquete modelo
    private TableroCoordenadas tablero;
    private CoordenadasHome home;

    //Atributo tipo objeto (clase ficha)
    private Ficha jugador;//Jugador principal
    private Ficha oponente;//Oponente

    //Estos atributos sirven para identificar el color de la ficha del jugador y el oponente
    private int colorJugadorId;
    private int colorOponenteId;

    //Este atributo nos ayuda a identificar el turno del jugador
    private boolean turnoJugador = true;

    //inicializando las clases Random,Dado y Colores
    private Random random = new Random();
    private Dado dado = new Dado(random, 0);
    private Colores colores = new Colores();

    //Constructor - Paremetros Panel(Control y Tablero) , tiene una variable tipo entero para el color del jugador principal
    public ControladorJuego(PanelControl panelControl, PanelTablero panelTablero, int pColorJugadorId) {
        //Panel(Viene del atributo = viene de los parametros
        this.panelControl = panelControl;
        //Panel(Viene del atributo = viene de los parametros
        this.panelTablero = panelTablero;
        this.colorJugadorId = colorJugadorId;

        tablero = new TableroCoordenadas();
        home = new CoordenadasHome();

        //Atributo = la variable del constructor
        //Identifica los id r=0,Amarillo=1,A=2,V=3
        colorJugadorId = pColorJugadorId;
        if (colorJugadorId < 0) {
            colorJugadorId = 0;
        }
        if (colorJugadorId > 3) {
            colorJugadorId = 3;
        }
        //Se empareja el juego según el color seleccionado en el combobox
        //Parejas: (Rojo y Amarillo) (Azul y Verde)
        if (colorJugadorId == 0) {
            colorOponenteId = 1;
        } else if (colorJugadorId == 1) {
            colorOponenteId = 0;
        } else if (colorJugadorId == 2) {
            colorOponenteId = 3;
        } else if (colorJugadorId == 3) {
            colorOponenteId = 2;
        }
        //Se indica el color del Jugador
        jugador = new Ficha(colorJugadorId);
        //Se indica el color del Oponente
        oponente = new Ficha(colorOponenteId);

        //Listeners
        //Escuchan las acciones del botón dado 
        panelControl.getBtnDado().addActionListener(this);
        //Escucha las acciones del botón Reinicio
        panelControl.getBtnReinicio().addActionListener(this);

        //Ubircar la ficha en home
        //Identifica las coordenadas del jugador y el oponente (rojo <-> amarillo) , (verde <-> azul)
        Coordenadas cJugador = home.getHome(colorJugadorId);
        Coordenadas cOponente = home.getHome(colorJugadorId);
        //Mover la ficha según si color y sus coordenadas
        panelTablero.moverFicha(colorJugadorId, cJugador.getX(), cJugador.getY());
        panelTablero.moverFicha(colorOponenteId, cOponente.getX(), cOponente.getY());
        //Aquí estamos llamando al método set del texto o label de turno disponible en panel control
        panelControl.setTextoTurno("Turno :" + new Colores().nombre(colorJugadorId));
        //Aquí estamos llamando al métos set del Número Dado para colocar el resultado del número del dado con el random
        panelControl.setNumeroDado(0);

    }

    //Método que actualiza el turno
    public void actualizarTurno() {
        //Se crea esta variable para actualizar la informacion del turno, según el color
        String nombreTurno;
        //Creamos un if para actualizar la informacion del turnoJugador
        if (turnoJugador) {
            nombreTurno = colores.nombre(colorJugadorId);
        } else {
            nombreTurno = colores.nombre(colorOponenteId);
        }
        panelControl.setTextoTurno(nombreTurno);
    }

    public void actualizarHomeGraficos() {
        //Ubircar la ficha en home
        //Identifica las coordenadas del jugador y el oponente (rojo <-> amarillo) , (verde <-> azul)
        Coordenadas cJugador = home.getHome(colorJugadorId);
        Coordenadas cOponente = home.getHome(colorJugadorId);
        //Mover la ficha según si color y sus coordenadas
        panelTablero.moverFicha(colorJugadorId, cJugador.getX(), cJugador.getY());
        panelTablero.moverFicha(colorOponenteId, cOponente.getX(), cOponente.getY());
    }

    public void reiniciar() {
        jugador.reset();
        oponente.reset();
        panelControl.setNumeroDado(0);
        actualizarHomeGraficos();
        actualizarTurno();
    }

    public void Jugar() {
        int informacionDado = dado.dadosAleatorios();
        panelControl.setNumeroDado(informacionDado);

        Ficha actual;
        int colorId;

        if (turnoJugador) {
            actual = jugador;
            colorId = colorJugadorId;
        } else {
            actual = oponente;
            colorId = colorOponenteId;
        }
        
    

    }

    @Override
    public void actionPerformed(ActionEvent e) {

    }

}
