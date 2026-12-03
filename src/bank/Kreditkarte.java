package bank;

import javax.swing.JOptionPane;

public class Kreditkarte extends NorekinuKarte {
	// ========== Atributi ========== //
	private static double kreditLimits;
	private static double procentuLikme; // piemēram, 0.15 (15%)

	// ========== Kreditkartes konstruktors ========== //
	public Kreditkarte(String number, String owner, String cvc, double balance,
			String PIN1, String PIN2, String pinKarte, boolean bloketa, String ownerNum,
			double kreditLimits, double procentuLikme) {

		// Padod virsklases NorekinuKarte mainīgos konstruktoram
		super(number, owner, cvc, balance, PIN1, PIN2, pinKarte, bloketa, ownerNum, "refuel");
		this.kreditLimits = kreditLimits;
		this.procentuLikme = procentuLikme;
	}// Kreditkarte konstruktors

	// ========== Get un Set metodes ========== //
	public double getKreditLimits() {
		return kreditLimits;
	}// getKreditLimits

	public void setKreditLimits(double kreditLimits) {
		if (kreditLimits >= 0) {
			this.kreditLimits = kreditLimits;
		}
	}// setKreditLimits

	public double getProcentuLikme() {
		return procentuLikme;
	}// getProcentuLikme

	public void setProcentuLikme(double procentuLikme) {
		if (procentuLikme >= 0) {
			this.procentuLikme = procentuLikme;
		}
	}// setProcentuLikme

	// ========== Kredītkartes metodes ========== //

	// Atgriež kopējo pieejamo summu (savs atlikums + kredītlimits)
	public double getKopejaisAtlikums() {
		return getBalance() + kreditLimits;
	}// getKopejaisAtlikums

	// Pirkums vai naudas izmaksa no kredīta (ja nepietiek parastā atlikuma)
	public boolean izmantotKreditu(double summa) {
		if (getBlocked()) {
			JOptionPane.showMessageDialog(null, "Karte ir nobloķēta!", "Kļūda!", JOptionPane.ERROR_MESSAGE);
			return false;
		}

		if (summa > 0 && summa <= getKopejaisAtlikums()) {
			double esosaNauda = getBalance();

			if (summa <= esosaNauda) {
				return withdrawMoney(summa);
			} else {
				double vajagNoKredita = summa - esosaNauda;
				if (esosaNauda > 0) {
					withdrawMoney(esosaNauda);
				}
				kreditLimits -= vajagNoKredita;
				return true;
			}
		}

		JOptionPane.showMessageDialog(null, "Pārsniegts pieejamais atlikums un kredītlimits!", "Kļūda!", JOptionPane.ERROR_MESSAGE);
		return false;
	}// izmantotKreditu

	// Aprēķina procentus par iztērēto kredītu
	public double aprekinatProcentus(double sakotnejaisLimits) {
		double izteretaisKredits = sakotnejaisLimits - kreditLimits;
		if (izteretaisKredits > 0) {
			return izteretaisKredits * procentuLikme;
		}
		return 0.0;
	}// aprekinatProcentus

	
	
	// ========== showKreditKarte ========== //
			 public static void showKreditKarte() {
				 JOptionPane.showMessageDialog(
	                     null,
	                     "Kartes numurs: " + number
	                     + "\nCVC: " + cvc
	                     + "\nPIN: " + pinKarte
	                     + "\nPIN1: " + PIN1
	                     + "\nPIN2: " + PIN2
	                     + "\nĪpašnieka numurs: " + ownerNum
	                     + "\nĪpašnieks: " + owner
	                     + "\nKredītlimits: " + kreditLimits + " EUR"
                         + "\nProcentu likme: " + procentuLikme
	                     ,"Karte veiksmīgi izveidota!",JOptionPane.PLAIN_MESSAGE, image
	                 );
			 }// showKreditKarte
	
	
	
}// class
