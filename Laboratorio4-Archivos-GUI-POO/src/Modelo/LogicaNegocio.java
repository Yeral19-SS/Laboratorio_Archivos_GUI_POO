
package Modelo;

import java.io.BufferedReader;

import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

//Clase que maneja la logica de negocio relacionada con los empleados

public class LogicaNegocio {
    
    //Ruta del archivo donde se almacenan los datos de los empleados
    private final String ruta = "empleado.txt";
    //Lista que contiene los empleados
    private ArrayList<Empleado> lista = new ArrayList<>();
    
    //Metodo que agrega un empleado al archivo
    //@param empleado El empleado a agregar.
    
    public void agregar(Empleado empleado){
        try(FileWriter fw = new FileWriter(ruta, true)){
            //Construye la cadena con los datos del empleado y la escribe en el archivo
           String cadena = empleado.getCodigo() + ";" + empleado.getNombre() + ";" + empleado.getSueldo() + System.lineSeparator();
            fw.write(cadena);
        } catch (IOException ex){
             // En caso de error, muestra un mensaje de error
             System.err.println("Error al agregar empleado: " + ex.getMessage());
        }
    }
    
    //Metodo para leer los datos de los empleados desde el archivo.
    //@return la lista de empleados leida desde el archivo.
    
    public ArrayList<Empleado> leer(){
        lista.clear(); //Limpia la lista de empleados
        try (BufferedReader fr = new BufferedReader(new FileReader(ruta))){
            String linea;
            //lLee cada linea del archivo
            while ((linea = fr.readLine()) != null){
              // Divide la linea en partes separadas por ";"
              String[] partes = linea.split(";");
              //Si hay tres partes (codigo, nombre, sueldo); crea un nuevo empleado y lo agrega a la lista
              if (partes.length == 3){
                  Empleado empleado = new Empleado(partes[0], partes[1], Double.parseDouble(partes[2]));
                  lista.add(empleado);
              } else {
                  //Si el formato de la linea es incorrecto, muestra un mensaje de error
                  System.err.println("Error de formato de linea: " + linea);
              }
            }
        } catch (IOException | NumberFormatException ex) {
            //En caso de error, muestra un mensaje de error
            System.err.println("Error al leer empleado: " + ex.getMessage());
        }
        return lista; //Devuelve la lista de empleados leida desde el archivo
    }
}
