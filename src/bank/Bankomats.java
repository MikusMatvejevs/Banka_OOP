package bank;

public class Bankomats {
	// ========== deposit ========== // 
    public void deposit(NorekinuKarte card, double amount) {
        card.depositMoney(amount);
    }// deposit
    
    // ========== withdraw ========== // 
    public boolean withdraw(NorekinuKarte card, double amount) {
        return card.withdrawMoney(amount);
    }// withdraw
}// class
