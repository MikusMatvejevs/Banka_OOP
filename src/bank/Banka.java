package bank;

import java.util.Random;
import java.util.regex.Pattern;
import java.util.ArrayList;
import javax.swing.JOptionPane;

public class Banka {


	// ========== main ========== // 
    public static void main(String[] args) {

        ArrayList<NorekinuKarte> cards = new ArrayList<>();
        Random random = new Random();

        int choice, choiceKarte, jane;

        do {

            String[] options = {
                "Izveidot norēķinu karti",
                "Izveidot kredītkarti",
                "Pieslēgties ar esošu karti",
                "Apskatīt kartes",
                "Dzēst karti",
                "Iziet"
            };

            choice = JOptionPane.showOptionDialog(
                null,
                "Ko vēlaties darīt?",
                "Banka",
                JOptionPane.DEFAULT_OPTION,
                JOptionPane.INFORMATION_MESSAGE,
                null,
                options,
                options[0]
            );

            switch (choice) {

                case 0: {
                	String owner = virknesParbaude("Ievadiet savu vārdu un uzvārdu: ");

                    if (owner != null && !owner.trim().isEmpty()) {

                        String number = "" + (random.nextInt(9) + 1);
                        for (int i = 0; i < 15; i++) {
                            number += random.nextInt(10);
                        }// i < 16

                        String cvc =  "" + (random.nextInt(900) + 100);
                        String pin1 = "" + (random.nextInt(9000) + 1000);
                        String PIN = "" +  (random.nextInt(9000) + 1000);
                        String pin2 = "" + (random.nextInt(90000) + 10000);
                        String ipNum = "LV" + (random.nextInt(90000) + 10000);
                        NorekinuKarte card = new NorekinuKarte(number, owner, cvc, 0.0, pin1, pin2, PIN, false, ipNum, "norekinu");
                        
                        cards.add(card);

                        NorekinuKarte.showNorekinuKarte();
                    }// if owner != null && !owner.trim().isEmpty()

                    break;
                }// case 0 - izveidot jaunu karti
                
                //kreditkarte
                case 1: {
                    boolean irParastaKarte = false;
                    for (int i = 0; i < cards.size(); i++) {
                    	// Ja elements nav Kreditkarte apakšklases instances, tā ir parasta karte
                        if (!(cards.get(i) instanceof Kreditkarte)) {
                            irParastaKarte = true;
                            break;
                        }
                    }

                    if (!irParastaKarte) {
                        JOptionPane.showMessageDialog(
                            null,
                            "Vispirms ir jāizveido parastā norēķinu karte!",
                            "Brīdinājums",
                            JOptionPane.WARNING_MESSAGE
                        );
                        break;
                    }

                    String owner = virknesParbaude("Ievadiet savu vārdu un uzvārdu: ");
                    // Turpina tikai tad, ja īpašnieka lauks nav tukšs un nav nospiests Cancel
                    if (owner != null && !owner.trim().isEmpty()) {
                        String limitaIevade = JOptionPane.showInputDialog(
                            null,
                            "Ievadiet kredītlimitu (EUR):"
                        );
                        if (limitaIevade == null) {
                            break;
                        }

                        String likmesIevade = JOptionPane.showInputDialog(
                            null,
                            "Ievadiet procentu likmi (piem., 0.15 = 15%):"
                        );
                        if (likmesIevade == null) {
                            break;
                        }

                        double kreditLimits;
                        double procentuLikme;
                        try {
                        	// Aizstāj komatu ar punktu un pārveido ievadi uz double
                            kreditLimits = Double.parseDouble(limitaIevade.trim().replace(",", "."));
                            procentuLikme = Double.parseDouble(likmesIevade.trim().replace(",", "."));
                        } catch (NumberFormatException e) {
                            JOptionPane.showMessageDialog(
                                null,
                                "Nederīga skaitļu ievade!",
                                "Kļūda!",
                                JOptionPane.ERROR_MESSAGE
                            );
                            break;
                        }

                        if (kreditLimits < 0 || procentuLikme < 0) {
                            JOptionPane.showMessageDialog(
                                null,
                                "Kredītlimits un procentu likme nevar būt negatīvi!",
                                "Kļūda!",
                                JOptionPane.ERROR_MESSAGE
                            );
                            break;
                        }

                        String number = "" + (random.nextInt(9) + 1);
                        for (int i = 0; i < 15; i++) {
                            number += random.nextInt(10);
                        }

                        String cvc = "" + (random.nextInt(900) + 100);
                        String pin1 = "" + (random.nextInt(9000) + 1000);
                        String PIN = "" + (random.nextInt(9000) + 1000);
                        String pin2 = "" + (random.nextInt(90000) + 10000);
                        String ipNum = "LV" + (random.nextInt(90000) + 10000);
                        
                        // Izveido jaunu Kreditkarte objektu ar sākuma bilanci 0.0
                        Kreditkarte kreditaKarte = new Kreditkarte(
                            number, owner, cvc, 0.0,
                            pin1, pin2, PIN, false, ipNum,
                            kreditLimits, procentuLikme
                        );

                        cards.add(kreditaKarte);

                        Kreditkarte.showKreditKarte();
                    }

                    break;
                }// case 1 - izveidot kredītkarti
                
                case 2: {
                    String cardNumber = virknesParbaude2("Ievadiet savu lietotāja numuru: ");

                    if (cardNumber != null && !cardNumber.trim().isEmpty()) {
                    	boolean found = false;
                        for (int i = 0; i < cards.size(); i++) {
                            if (cards.get(i).getOwnerNum().equals(cardNumber.trim())) {
                                found = true;
                                
                                if(cards.get(i).getBlocked()) {
                                	JOptionPane.showMessageDialog(null, "Karte ir nobloķēta!", "Kļūda!", JOptionPane.ERROR_MESSAGE);
                                	break;
                                }// if !cards.get(i).getBlocked() - ja nobloķeta
                                
                                String cardPIN1 = virknesParbaude3("Ievadiet savas kartes PIN1:");
                            	if(cardPIN1 == null) {
                            		break;
                                }// if cardPIN2 == null (cancel)
                            	
                            	if(!cardPIN1.equals(cards.get(i).getPIN1())) {
                            		JOptionPane.showMessageDialog(null, "Nederīgi dati vai datu ievade!", "Kļūda!", JOptionPane.ERROR_MESSAGE);
                            		break;
                            	}// if cardPIN1 == cards.get(i).getPIN1()
                                do {
                                String[] optionsKarte = {
                                        "Uzkrāta nauda",
                                        "Pin kods",
                                        "Bloķet", 
                                        "Atriezties"
                                    };
                                
                                choiceKarte = JOptionPane.showOptionDialog(
                                        null,
                                        "Sveicināts, " + cards.get(i).getOwner(),
                                        "Banka",
                                        JOptionPane.DEFAULT_OPTION,
                                        JOptionPane.INFORMATION_MESSAGE,
                                        null,
                                        optionsKarte,
                                        optionsKarte[0]
                                    );
                                
                                if(choiceKarte == -1) {
                                	choiceKarte = 3;
                                }// if choiceKarte == -1 (cancel)
                                	      
                                switch(choiceKarte) {
                                case 0:{
                                	JOptionPane.showMessageDialog(null, "Kartes atlikums: " + cards.get(i).getBalance() + " EUR");
                                	break;
                                }// case 0 - Uzkrāta nauda
                                case 1:{
                                	String cardPIN2 = virknesParbaude4("Ievadiet savas kartes PIN2:");
                                	if(cardPIN2 == null) {
                                		break;
                                    }// if cardPIN2 == null (cancel)
                                	
                                	if(cardPIN2.equals(cards.get(i).getPIN2())) {
                                		JOptionPane.showMessageDialog(null, "Kartes pin kods: " + cards.get(i).getpinKarte());
                                		break;
                                	}// if cardPIN2 == cards.get(i).getPIN2()
                                	JOptionPane.showMessageDialog(null, "Nederīgi dati vai datu ievade!", "Kļūda!", JOptionPane.ERROR_MESSAGE);
                                	break;
                                	}// case 1 - Pin kods
                                case 2:{
                                	String cardPIN2 = (String) JOptionPane.showInputDialog(null, "Ievadiet savas kartes PIN2:");
                                	if(cardPIN2 == null) {
                                		break;
                                    }// if cardPIN2 == null (cancel)
                                	
                                	if(cardPIN2.equals(cards.get(i).getPIN2())) {
                                		String[] JaNe = {"Ja", "Ne"};
                                        
                                		jane = JOptionPane.showOptionDialog(
                                                null,
                                                "Vai Jūs gribat nobloķet karti?",
                                                "",
                                                JOptionPane.DEFAULT_OPTION,
                                                JOptionPane.INFORMATION_MESSAGE,
                                                null,
                                                JaNe,
                                                JaNe[0]
                                            );
                                		if(jane == 0) {
                                			NorekinuKarte card = new NorekinuKarte(cards.get(i).getNumber(), cards.get(i).getOwner(), cards.get(i).getCVC(), cards.get(i).getBalance(),
                                					cards.get(i).getPIN1(), cards.get(i).getPIN2(), cards.get(i).getpinKarte(), true, cards.get(i).getOwnerNum(), "cardBlock");
                                			//cards.get(i).makeAnImage("cardBlock");
                                			cards.get(i).cardBlock();
                                			cards.set(i, card);
                                			JOptionPane.showMessageDialog(null, "Jūsu karte veiksmīgi nobloķēta!", "", JOptionPane.INFORMATION_MESSAGE, cards.get(i).image);
                                			break;
                                		}
                                		break;
                                	}// if cardPIN2 == cards.get(i).getPIN2()
                                	JOptionPane.showMessageDialog(null, "Nederīgi dati vai datu ievade!", "Kļūda!", JOptionPane.ERROR_MESSAGE);
                                	break;
                                }// case 2 - Bloķet
                                case 3: break;
                                }// switch "choicerKarte"
                                
                                }while(choiceKarte != 3); // do...while{}
                             
                                break;
                            }// if cards.get(i).getNumber().equals(cardNumber.trim())
                        }// i < cards.size()

                        if (!found) {
                            JOptionPane.showMessageDialog(null, "Karte netika atrasta!");
                        }// if !found
                    }// if cardNumber != null && !cardNumber.trim().isEmpty()

                    break;
                }// case 2 - kartes metodes
                
                // ========== apskatīt kartes ========== //
                case 3: {
                    if (cards.isEmpty()) {
                        JOptionPane.showMessageDialog(null, "Nav izveidotu karšu!", "Kļūda!", JOptionPane.ERROR_MESSAGE);
                        break;
                    }

                    String karshuSaraksts = "";
                    for (int i = 0; i < cards.size(); i++) {
                    	// Nosaka kartes statusu atkarībā no bloķēšanas pazīmes
                        String statuss = cards.get(i).getBlocked() ? "Bloķēta" : "Aktīva";
                        karshuSaraksts += (i + 1) + ". Īpašnieks: " + cards.get(i).getOwner()
                                + " | Īpašnieka nr.: " + cards.get(i).getOwnerNum()
                                + " | Kartes nr.: " + cards.get(i).getNumber()
                                + " | Atlikums: " + cards.get(i).getBalance() + " EUR"
                                + " | Statuss: " + statuss + "\n";
                    }

                    JOptionPane.showMessageDialog(null, karshuSaraksts, "Izveidotās kartes", JOptionPane.INFORMATION_MESSAGE);
                    break;
                }// case 3 - apskatīt kartes
                
                // ========== dzēst karti ========== //
                case 4: {
                	// Pārbauda, vai ir izveidotas kartes, ko var izdzēst
                    if (cards.isEmpty()) {
                        JOptionPane.showMessageDialog(null, "Nav izveidotu karšu!", "Kļūda!", JOptionPane.ERROR_MESSAGE);
                        break;
                    }

                    String dzestNumurs = JOptionPane.showInputDialog(null, "Ievadiet dzēšamās kartes īpašnieka numuru:");
                    if (dzestNumurs == null) {
                        break;
                    }
                    if (dzestNumurs.trim().isEmpty()) {
                        JOptionPane.showMessageDialog(null, "Nederīgi dati vai datu ievade!", "Kļūda!", JOptionPane.ERROR_MESSAGE);
                        break;
                    }

                    boolean atrasta = false;
                    // Meklē dzēšamo karti pēc īpašnieka numura
                    for (int i = 0; i < cards.size(); i++) {
                        if (cards.get(i).getOwnerNum().equals(dzestNumurs.trim())) {
                            atrasta = true;

                            String parbaudePIN2 = JOptionPane.showInputDialog(null, "Ievadiet savas kartes PIN2:");
                            if (parbaudePIN2 == null) {
                                break;
                            }

                            if (!parbaudePIN2.equals(cards.get(i).getPIN2())) {
                                JOptionPane.showMessageDialog(null, "Nederīgi dati vai datu ievade!", "Kļūda!", JOptionPane.ERROR_MESSAGE);
                                break;
                            }
                            // Apstiprinājuma logs pirms dzēšanas (noklusēti izvēlēts "Nē")
                            String[] apstiprinajumaOpcijas = {"Jā", "Nē"};
                            int apstiprinajums = JOptionPane.showOptionDialog(
                                null,
                                "Vai tiešām vēlaties dzēst karti?",
                                "Dzēst karti",
                                JOptionPane.DEFAULT_OPTION,
                                JOptionPane.WARNING_MESSAGE,
                                null,
                                apstiprinajumaOpcijas,
                                apstiprinajumaOpcijas[1]
                            );

                            if (apstiprinajums == 0) {
                                cards.remove(i);
                                JOptionPane.showMessageDialog(null, "Karte veiksmīgi dzēsta!");
                            }
                            break;
                        }
                    }

                    if (!atrasta) {
                        JOptionPane.showMessageDialog(null, "Karte netika atrasta!", "Kļūda!", JOptionPane.ERROR_MESSAGE);
                    }

                    break;
                }// case 4 - dzēst karti

                case 5:{
                    JOptionPane.showMessageDialog(
                        null,
                        "Uz redzēšanos!"
                    );
                    break;
                }// case 5 - iziet
            }// switch "choice" - main menu
        }while (choice != 5 && choice != -1); // do...while{}
    }// main
    
    
    // ========== virknesParbaude ========== // - parbauda ievadito vardu un uzvardu
    static String virknesParbaude(String notification){
    	String virkne;
    	
    	do{
    	
    	virkne = JOptionPane.showInputDialog(notification);
    	
    	if(virkne == null || virkne.length() < 3){
    	return null;
    	} else {
    	virkne = virkne.trim();
    	}
    	
    	}while(!Pattern.matches("^[\\p{L} ]+$", virkne));
    	return virkne;
    	}// virknesParbaude
    
    // ========== virknesParbaude2 ========== // - parbauda lietotaja numuru
    static String virknesParbaude2(String notification){
    	String virkne;
    	
    	do{
    	
    	virkne = JOptionPane.showInputDialog(notification);
    	
    	if(virkne == null || virkne.length() < 3){
    	return null;
    	} else {
    	virkne = virkne.trim();
    	}
    	
    	}while(!Pattern.matches("^LV\\d{5}$", virkne));
    	return virkne;
    	}// virknesParbaude2
    
    
 // ========== virknesParbaude3 ========== // - parbauda PIN1
    static String virknesParbaude3(String notification){
    	String virkne;
    	
    	do{
    	
    	virkne = JOptionPane.showInputDialog(notification);
    	
    	if(virkne == null || virkne.length() < 3){
    	return null;
    	} else {
    	virkne = virkne.trim();
    	}
    	
    	}while(!Pattern.matches("^\\d{4}$", virkne));
    	return virkne;
    	}// virknesParbaude3
    
    
    // ========== virknesParbaude4 ========== // - parbauda PIN2
    static String virknesParbaude4(String notification){
    	String virkne;
    	
    	do{
    	
    	virkne = JOptionPane.showInputDialog(notification);
    	
    	if(virkne == null || virkne.length() < 3){
    	return null;
    	} else {
    	virkne = virkne.trim();
    	}
    	
    	}while(!Pattern.matches("^\\d{5}$", virkne));
    	return virkne;
    	}// virknesParbaude4
    
  }// class
