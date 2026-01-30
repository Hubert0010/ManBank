/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package banque;

/**
 *
 * @author HP
 */
public class Banque {

  private double crédit;
  private double débit;
  
  public Banque (double monnaie,double francs)
  {
      crédit=francs;
      débit=monnaie;
    }
  
  public Banque copie()
  {
      Banque retiré=new Banque(crédit,débit);
      return retiré;
  }
  
  public void afficher()
  {
      System.out.println("Il a retiré :" +crédit+ " avec :" +débit+ " de monnaie :");
  }
    
}
