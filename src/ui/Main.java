package ui;

import data.GestorDatos;
import model.Tour;

public class Main {

    public static void main(String[] args) {

        GestorDatos gestor = new GestorDatos();

        gestor.cargarDatos("resources/tours.txt");

        System.out.println("=== LISTA COMPLETA DE TOURS ===");

        for (Tour tour : gestor.getListaTours()) {
            System.out.println(tour);
        }

        System.out.println("\n=== TOURS CON PRECIO MAYOR A 1000 ===");

        for (Tour tour : gestor.getListaTours()) {

            if (tour.getPrecio() > 1000) {
                System.out.println(tour);
            }
        }
    }

}
