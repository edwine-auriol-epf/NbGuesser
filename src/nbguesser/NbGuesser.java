/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package nbguesser;
import java.util.Scanner;

/**
 *
 * @author edwin
 */
public class NbGuesser {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int nombreMystere = (int) (Math.random() * 100) + 1;

       
        System.out.println("Trouver un nombre entre 1 et 100.");

        System.out.println("Nombre mystère (test) : " + nombreMystere);
        System.out.print("Entrez un nombre entre 1 et 100 : ");
        int proposition = scanner.nextInt();

        System.out.println("Vous avez proposé : " + proposition);
        if (proposition < nombreMystere) {
        System.out.println("C'est plus !");
        } else if (proposition > nombreMystere) {
        System.out.println("C'est moins !");
        } else {
        System.out.println("Bravo !");
        }

        scanner.close();

    }
    
}
