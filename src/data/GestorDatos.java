package data;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;

import model.Tour;

/**
 * 
 * Clase encargada de leer el archivo y gestionar los datos entregados en una coleccion de objetos ArrayList
 */
public class GestorDatos {
    
    private String rutaArchivo;
    
    public GestorDatos(String rutaArchivo) {
        this.rutaArchivo = rutaArchivo;
    }
    
    public ArrayList<Tour> cargarTours() {
        
        ArrayList<Tour> listaTours = new ArrayList<>();        
    
    try {
        BufferedReader lector = new BufferedReader(new FileReader(rutaArchivo));
        String linea;
                
        while ((linea = lector.readLine()) != null) {
            
            String[] partes = linea.split(";");
    
            if(partes.length == 4) {
                String nombre = partes[0].trim();
                String tipo = partes[1].trim();
                
                try {
                    int capacidad = Integer.parseInt(partes[2].trim());
                    double precio = Double.parseDouble(partes[3].trim());
                    
                    Tour tour = new Tour(nombre, tipo, capacidad, precio);
                    listaTours.add(tour);
                    
                } catch (NumberFormatException e) {
                    System.out.println("Error en formato numérico en línea:" + linea);
                }
                        
        }
    }
    
    // cerrar lector
        lector.close();
    
        } catch (IOException e) {
            System.out.println("Error al leer archivo: " + e.getMessage());
        }

    return listaTours;
    
    }
  
}
