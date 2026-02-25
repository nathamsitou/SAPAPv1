/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Vista;

import Controlador.Gestor;
import java.util.Scanner;


public class Interfaz {
    private Gestor gestor;
    private Scanner lector;

    public Interfaz(Gestor gestor) {
        this.gestor = gestor;
       lector = new Scanner(System.in);
    }
    
    public void iniciarSesion(){
        System.out.println("Ingrese su Usuario");
        String usuario = lector.nextLine();
        System.out.println("Ingrese su Contraseña");
        String contraseña = lector.nextLine();
        this.gestor.iniciarSesion(usuario, contraseña);
    }
    public void VerificarInicioDeSesion(boolean comp){
     if (comp == true){
            System.out.println("aca se daria acceso al menu dependiendo del rol del usuario");
        }else{
            System.err.println("Porfavor vuelva a ingresar");
            iniciarSesion();
        }
    }
    
    public int menu(){
    int x = 0;
    
    return x;
    }
    
}
