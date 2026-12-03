package bank;

import java.awt.Image;
import java.net.URL;
import java.util.Random;

import javax.swing.ImageIcon;
import javax.swing.JOptionPane;

public class NorekinuKarte {
	// ========== Attributes ========== //
	 public static String number;
	 public static String owner;
	 public static String cvc;
	 public double balance;
	 public static String PIN1;
	 public static String PIN2;
	 public static String pinKarte;
	 public boolean bloketa = false;
	 public static String ownerNum;
	 public static ImageIcon image;
	 
	 // ========== NorekinuKarte konstruktors ========== //
	 public NorekinuKarte(String number, String owner, String cvc, double balance, String PIN1, String PIN2, String pinKarte, boolean bloketa, String ownerNum, String way) {
	    this.number = number;
	    this.owner = owner;
	    this.cvc = cvc;
	    this.balance = balance;
	    this.PIN1 = PIN1;
	    this.PIN2 = PIN2;
	    this.pinKarte = pinKarte;
	    this.bloketa = bloketa;
	    this.ownerNum = ownerNum;
	    image = makeAnImage(way);
	 }// NorekinuKarte konstruktors
	
	 
	 
	 //get metodes
	 // ========== getNumber ========== // - Atgriež numuru
	 public String getNumber() {
		    return number;
	 }// getNumber
	 
   	 // ========== getOwner ========== // - Atgriež īpašnieka vārdu un uzvārdu
		 public String getOwner() {
			    return owner;
     }// getOwner
	 
	 // ========== getCVC ========== // - Atgriež CVC
	    public String getCVC() {
			   return cvc;
	 }// getCVC
				 
	 // ========== getBalance ========== // - Atgriež naudas daudzumu
	 public double getBalance() {
		 return balance;
	 }// getBalance
	 
	 // ========== getBalance ========== // - Atgriež naudas daudzumu
	 public String getPIN1() {
		 return PIN1;
	 }// getBalance	 
	 
	 // ========== getBalance ========== // - Atgriež naudas daudzumu
	 public String getPIN2() {
		 return PIN2;
	 }// getBalance	 
	 
	 // ========== getBalance ========== // - Atgriež naudas daudzumu
	 public String getpinKarte() {
		 return pinKarte;
	 }// getBalance	 
	 
	// ========== getBlocked ========== // - Atgriež kartes bloķešanas statusu
	public boolean getBlocked() {
		   return bloketa;
	}// getBlocked	
	 
	// ========== getOwnerNum ========== // - Atgriež īpašnieka numuru
		public String getOwnerNum() {
			   return ownerNum;
		}// getOwnerNum	
	 
	// kartes metodes 
	// ========== depositMoney ========== // - Naudas iemaksa
	 public void depositMoney(double amount) {
	    if (amount > 0) {
	        balance += amount;
	    }// if amount > 0
	}// depositMoney

	 
	// ========== withdrawMoney ========== // - Naudas izmaksa
	public boolean withdrawMoney(double amount) {
	    if (amount > 0 && amount <= balance) {
	        balance -= amount;
	        return true;
	    }// if amount > 0 && amount <= balance
	    JOptionPane.showMessageDialog(null, "Nevar izpildīt operāciju naudas pietrūkšanas dēļ!", "Kļūda!", JOptionPane.ERROR_MESSAGE);
	    return false;
	}// withdrawMoney
	
	
	// ========== cardBlock ========== // - Nobloķe kartu
		 public boolean cardBlock() {
			 return bloketa = true;
	}// cardBlock
		 
		 
		 // ========== makeAnImage ========== // 
		 public ImageIcon makeAnImage(String way) {
				if(!way.endsWith(".jpg")) {
					way += ".jpg";
				}
				URL Resource = getClass().getResource("/image/" + way);
				if(Resource != null) {
					return new ImageIcon(new ImageIcon(Resource).getImage().getScaledInstance(100, 100, Image.SCALE_SMOOTH));
				} else {
					JOptionPane.showMessageDialog(null, "Can not find any images: " + way, "Warning", JOptionPane.WARNING_MESSAGE);
					return null;
				}
			}// makeAnImage	 
		 
		 
		 // ========== showNorekinuKarte ========== //
		 public static void showNorekinuKarte() {
			 JOptionPane.showMessageDialog(
                     null,
                     "Kartes numurs: " + number
                     + "\nCVC: " + cvc
                     + "\nPIN: " + pinKarte
                     + "\nPIN1: " + PIN1
                     + "\nPIN2: " + PIN2
                     + "\nĪpašnieka numurs: " + ownerNum
                     + "\nĪpašnieks: " + owner
                     ,"Karte veiksmīgi izveidota!",JOptionPane.PLAIN_MESSAGE, image
                 );
		 }// showNorekinuKarte
}// class
