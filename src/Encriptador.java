/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author DAVID
 */
public class Encriptador {

    private static Encriptador instancia;

    private FileReader lector;
    private FileEncryptor cifrador;
    private FileWriter escritor;

    private Encriptador(){
        lector = new FileReader();
        cifrador = new FileEncryptor();
        escritor = new FileWriter();
    }

    public static Encriptador getInstancia(){

        if(instancia == null){
            instancia = new Encriptador();
        }

        return instancia;
    }

    public void encriptarArchivo(String entrada, String salida){

        String contenido = lector.leer(entrada);

        String encriptado = cifrador.encriptar(contenido);

        escritor.escribir(salida, encriptado);
    }

    public void desencriptarArchivo(String entrada, String salida){

        String contenido = lector.leer(entrada);

        String desencriptado = cifrador.desencriptar(contenido);

        escritor.escribir(salida, desencriptado);
    }
}