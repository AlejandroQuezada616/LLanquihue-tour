package data;

import model.Tour;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;

public class GestorDatos {

    private ArrayList<Tour> listaTours;

    public GestorDatos() {
        listaTours = new ArrayList<>();
    }

    public void cargarDatos(String rutaArchivo) {

        try (BufferedReader br = new BufferedReader(new FileReader(rutaArchivo))) {

            String linea;

            while ((linea = br.readLine()) != null) {

                String[] datos = linea.split(";");

                String nombre = datos[0];
                String ubicacion = datos[1];
                int precio = Integer.parseInt(datos[2]);

                Tour tour = new Tour(nombre, ubicacion, precio);

                listaTours.add(tour);
            }

        } catch (IOException e) {
            System.out.println("Error al leer el archivo: " + e.getMessage());
        }
    }

    public ArrayList<Tour> getListaTours() {
        return listaTours;
    }

}
