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
        int proposition = 0;
        int tentatives = 0;
       
        System.out.println("Trouver un nombre entre 1 et 100.");

        
        while (proposition != nombreMystere) {

        System.out.print("Entrez un nombre : ");
        proposition = scanner.nextInt();

        tentatives++;

        if (proposition < nombreMystere) {
            System.out.println("C'est plus !");
        } else if (proposition > nombreMystere) {
            System.out.println("C'est moins !");
        } else {
            System.out.println("Bravo !");
            System.out.println("Nombre de tentatives : " + tentatives);
        }
    }


        scanner.close();

    }
    
}
