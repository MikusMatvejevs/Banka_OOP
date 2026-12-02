package bank;

public class Bankomats {

    // ========== deposit ========== //
    public void deposit(NorekinuKarte card, double amount) {

        if (card == null) {
            return;
        }

        card.depositMoney(amount);

    }// deposit


    // ========== withdraw ========== //
    public boolean withdraw(NorekinuKarte card, double amount) {

        if (card == null) {
            return false;
        }

        // Ja karte ir kredītkarte, izmanto kredīta funkcionalitāti
        if (card instanceof Kreditkarte) {
            Kreditkarte kreditaKarte = (Kreditkarte) card;
            return kreditaKarte.izmantotKreditu(amount);
        }

        return card.withdrawMoney(amount);

    }// withdraw

}// class