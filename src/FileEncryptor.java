/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author DAVID
 */
public class FileEncryptor {

    // Encripta texto
    public String encriptar(String textoCrudo){

        String invertido = "";

        for (int i = textoCrudo.length() - 1; i >= 0; i--){
            invertido += textoCrudo.charAt(i);
        }

        return invertido;
    }

    // Desencripta 
    public String desencriptar(String textoEncriptado){

        String original = "";

        for (int i = textoEncriptado.length() - 1; i >= 0; i--){
            original += textoEncriptado.charAt(i);
        }

        return original;
    }
}