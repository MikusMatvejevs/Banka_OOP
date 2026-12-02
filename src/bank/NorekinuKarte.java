package bank;

import javax.swing.JOptionPane;

public class NorekinuKarte {
	// ========== Attributes ========== //
	 private String number;
	 private String owner;
	 private String cvc;
	 private double balance;
	 private String PIN1;
	 private String PIN2;
	 private String pinKarte;
	 private boolean bloketa = false;
	 private String ownerNum;
	 
	 
	 // ========== NorekinuKarte konstruktors ========== //
	 public NorekinuKarte(String number, String owner, String cvc, double balance, String PIN1, String PIN2, String pinKarte, boolean bloketa, String ownerNum) {
	    this.number = number;
	    this.owner = owner;
	    this.cvc = cvc;
	    this.balance = balance;
	    this.PIN1 = PIN1;
	    this.PIN2 = PIN2;
	    this.pinKarte = pinKarte;
	    this.bloketa = bloketa;
	    this.ownerNum = ownerNum;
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
	 
		// ========== Set metodes ========== //

		public void setNumber(String number) {
		    this.number = number;
		}

		public void setOwner(String owner) {
		    this.owner = owner;
		}

		public void setCVC(String cvc) {
		    this.cvc = cvc;
		}

		public void setBalance(double balance) {
		    if (Double.isFinite(balance) && balance >= 0) {
		        this.balance = balance;
		    }
		}

		public void setPIN1(String PIN1) {
		    this.PIN1 = PIN1;
		}

		public void setPIN2(String PIN2) {
		    this.PIN2 = PIN2;
		}

		public void setPinKarte(String pinKarte) {
		    this.pinKarte = pinKarte;
		}

		public void setBlocked(boolean bloketa) {
		    this.bloketa = bloketa;
		}

		public void setOwnerNum(String ownerNum) {
		    this.ownerNum = ownerNum;
		}
		
	// kartes metodes 
		
		// ========== depositMoney ========== // - Naudas iemaksa
		public void depositMoney(double amount) {

		    if (bloketa) {
		        JOptionPane.showMessageDialog(
		            null,
		            "Karte ir nobloķēta!",
		            "Kļūda!",
		            JOptionPane.ERROR_MESSAGE
		        );
		        return;
		    }

		    if (Double.isFinite(amount) && amount > 0) {
		        balance += amount;
		    } else {
		        JOptionPane.showMessageDialog(
		            null,
		            "Nederīga summa!",
		            "Kļūda!",
		            JOptionPane.ERROR_MESSAGE
		        );
		    }

		}// depositMoney
	 
		// ========== withdrawMoney ========== // - Naudas izmaksa
		public boolean withdrawMoney(double amount) {

		    if (bloketa) {
		        JOptionPane.showMessageDialog(
		            null,
		            "Karte ir nobloķēta!",
		            "Kļūda!",
		            JOptionPane.ERROR_MESSAGE
		        );
		        return false;
		    }

		    if (!Double.isFinite(amount) || amount <= 0) {
		        JOptionPane.showMessageDialog(
		            null,
		            "Nederīga summa!",
		            "Kļūda!",
		            JOptionPane.ERROR_MESSAGE
		        );
		        return false;
		    }

		    if (amount <= balance) {
		        balance -= amount;
		        return true;
		    }

		    JOptionPane.showMessageDialog(
		        null,
		        "Nevar izpildīt operāciju naudas pietrūkšanas dēļ!",
		        "Kļūda!",
		        JOptionPane.ERROR_MESSAGE
		    );

		    return false;

		}// withdrawMoney
	
	
	// ========== cardBlock ========== // - Nobloķe kartu
		 public boolean cardBlock() {
			 return bloketa = true;
		}// cardBlock
}// class
