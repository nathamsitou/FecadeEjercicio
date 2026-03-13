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

public class FileReader {

    // Lee el contenido de un archivo
    public String leer(String ruta){

        try{
            return new String(Files.readAllBytes(Paths.get(ruta)));
        }catch(Exception e){
            e.printStackTrace();
        }

        return "";
    }
}
