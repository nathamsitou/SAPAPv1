/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controlador;
import Modelo.Usuario;
import Vista.Interfaz;

public class Gestor {
    private Interfaz interfaz;

    public Gestor() {
        interfaz = new Interfaz(this);
        interfaz.iniciarSesion();
    }
    
    public void iniciarSesion(String usuario,String contraseña){
    boolean comp = false;
    String prueba = "Pepito123";
    String pruebaContraseña ="mamitasClub";
    if(usuario.equals(prueba) && contraseña.equals(pruebaContraseña)){
    comp = true;
    }else{
        System.err.println("Usuario o Contraseña invalidos");
    comp = false;
    } 
    this.interfaz.VerificarInicioDeSesion(comp);
    } 
}
