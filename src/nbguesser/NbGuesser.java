/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package nbguesser;

/**
 *
 * @author edwin
 */
public class NbGuesser {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        int nombreMystere = (int) (Math.random() * 100) + 1;

       
        System.out.println("Trouver un nombre entre 1 et 100.");

        System.out.println("Nombre mystère (test) : " + nombreMystere);

    }
    
}
