package bank;

import java.awt.Image;
import java.io.Serializable;
import java.net.URL;
import javax.swing.ImageIcon;
import javax.swing.JOptionPane;

public class NorekinuKarte implements Serializable {
	private static final long serialVersionUID = 1L;

	// ========== Attributes (private, katram objektam savi) ========== //
	private String number;
	private String owner;
	private String cvc;
	private double balance;
	private String PIN1;
	private String PIN2;
	private String pinKarte;
	private boolean bloketa;
	private String ownerNum;
	private transient ImageIcon image;

	// ========== Konstruktori ========== //
	// Tukšais konstruktors (Java Bean prasība)
	public NorekinuKarte() {
		this("", "", "", 0.0, "", "", "", false, "", "norekinu");
	}// tukšais konstruktors

	// Konstruktors bez attēla (attēls "norekinu")
	public NorekinuKarte(String number, String owner, String cvc, double balance, String PIN1, String PIN2,
			String pinKarte, boolean bloketa, String ownerNum) {
		this(number, owner, cvc, balance, PIN1, PIN2, pinKarte, bloketa, ownerNum, "norekinu");
	}// konstruktors

	// Pilnais konstruktors ar attēla nosaukumu
	public NorekinuKarte(String number, String owner, String cvc, double balance, String PIN1, String PIN2,
			String pinKarte, boolean bloketa, String ownerNum, String way) {
		this.number = number;
		this.owner = owner;
		this.cvc = cvc;
		this.balance = balance;
		this.PIN1 = PIN1;
		this.PIN2 = PIN2;
		this.pinKarte = pinKarte;
		this.bloketa = bloketa;
		this.ownerNum = ownerNum;
		this.image = makeAnImage(bloketa ? "cardBlock" : way);
	}// NorekinuKarte konstruktors

	// ========== get metodes ========== //
	public String getNumber() { return number; }
	public String getOwner() { return owner; }
	public String getCVC() { return cvc; }
	public double getBalance() { return balance; }
	public String getPIN1() { return PIN1; }
	public String getPIN2() { return PIN2; }
	public String getpinKarte() { return pinKarte; }
	public boolean getBlocked() { return bloketa; }
	public String getOwnerNum() { return ownerNum; }
	public ImageIcon getImage() { return image; }

	// ========== set metodes ========== //
	public void setNumber(String number) { this.number = number; }

	public void setOwner(String owner) {
		if (owner != null && !owner.trim().isEmpty()) {
			this.owner = owner.trim();
		}
	}// setOwner

	public void setCVC(String cvc) { this.cvc = cvc; }

	public void setBalance(double balance) {
		if (balance >= 0) {
			this.balance = balance;
		}
	}// setBalance

	public void setPIN1(String PIN1) { this.PIN1 = PIN1; }
	public void setPIN2(String PIN2) { this.PIN2 = PIN2; }
	public void setpinKarte(String pinKarte) { this.pinKarte = pinKarte; }
	public void setOwnerNum(String ownerNum) { this.ownerNum = ownerNum; }
	public void setImage(String way) { this.image = makeAnImage(way); }

	// ========== kartes metodes ========== //
	// Naudas iemaksa
	public void depositMoney(double amount) {
		if (amount > 0) {
			balance += amount;
		}// if amount > 0
	}// depositMoney

	// Naudas izmaksa
	public boolean withdrawMoney(double amount) {
		if (amount > 0 && amount <= balance) {
			balance -= amount;
			return true;
		}// if amount > 0 && amount <= balance
		JOptionPane.showMessageDialog(null, "Nevar izpildīt operāciju naudas pietrūkšanas dēļ!", "Kļūda!", JOptionPane.ERROR_MESSAGE);
		return false;
	}// withdrawMoney

	// Nobloķē kartu (un nomaina attēlu uz "cardBlock"); objekts paliek tā pati klase
	public boolean cardBlock() {
		bloketa = true;
		image = makeAnImage("cardBlock");
		return true;
	}// cardBlock

	// ========== makeAnImage ========== //
	public ImageIcon makeAnImage(String way) {
		if (!way.endsWith(".jpg")) {
			way += ".jpg";
		}
		URL resource = getClass().getResource("/image/" + way);
		if (resource != null) {
			return new ImageIcon(new ImageIcon(resource).getImage().getScaledInstance(100, 100, Image.SCALE_SMOOTH));
		}
		return null; // attēls nav atrasts, karte darbojas arī bez tā
	}// makeAnImage

	// ========== Informācija par karti ========== //
	protected String getKartesInfo() {
		return "Kartes numurs: " + number
				+ "\nCVC: " + cvc
				+ "\nPIN: " + pinKarte
				+ "\nPIN1: " + PIN1
				+ "\nPIN2: " + PIN2
				+ "\nĪpašnieka numurs: " + ownerNum
				+ "\nĪpašnieks: " + owner;
	}// getKartesInfo

	// ========== showNorekinuKarte (tagad objekta metode) ========== //
	public void showNorekinuKarte() {
		JOptionPane.showMessageDialog(null, getKartesInfo(), "Karte veiksmīgi izveidota!",
				JOptionPane.PLAIN_MESSAGE, image);
	}// showNorekinuKarte
}// class