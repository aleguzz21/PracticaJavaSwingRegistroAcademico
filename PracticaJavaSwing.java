/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package practicajavaswing;

/**
 *
 * @author DELL
 */
public class PracticaJavaSwing {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
       RegistroMetodos resultado = new RegistroMetodos();
       double calculo = resultado.sumarRegistros(11.1, 10.2, 10.2, 10.3);
        System.out.println(resultado.sumarRegistros(11.0, 12.4, 17.0, 10.2));
        System.out.println("suma con el objeto calcular.... "+calculo);
    }
    
}
