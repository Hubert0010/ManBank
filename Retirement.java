
/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package banque;

import java.util.Scanner;

/**
 *
 * @author HP
 */
public class Retirement {
    
    public static void main(String args[])
    {
        double crédit,débit;
        Scanner sc = new Scanner(System.in);
        System.out.println("Veuillez entrer le debit souhaité :");
        débit=sc.nextDouble();
        
        System.out.println("Choisissez le credit autorisée : ");
        crédit=sc.nextDouble();
        
        
        Banque personne1=new Banque(crédit,débit);
        Banque personne2;
        personne2=personne1.copie();
        personne2.afficher();
    }
    
}
