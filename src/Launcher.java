/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */

/**
 *
 * @author DAVID
 */
public class Launcher {

    public static void main(String[] args) {

        Encriptador enc = Encriptador.getInstancia();

        enc.encriptarArchivo("archivo.txt", "archivo_encriptado.txt");
        enc.desencriptarArchivo("archivo_encriptado.txt", "archivo_descifrado.txt");

    }
}
