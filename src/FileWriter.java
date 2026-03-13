/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author DAVID
 */
import java.nio.file.Files;
import java.nio.file.Paths;

public class FileWriter {

    // Escribe contenido en archivo
    public void escribir(String ruta, String texto){

        try{
            Files.write(Paths.get(ruta), texto.getBytes());
            System.out.println("Archivo guardado en: " + ruta);
        }catch(Exception e){
            e.printStackTrace();
        }

    }
}