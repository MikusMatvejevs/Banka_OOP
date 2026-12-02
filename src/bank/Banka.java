package bank;

import java.util.Random;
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
                "Iziet",
                "Slepenais",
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
                    String owner = JOptionPane.showInputDialog(
                        null,
                        "Ievadiet vārdu un uzvārdu:"
                    );

                    if (owner != null && !owner.trim().isEmpty()) {

                        String number = "" + (random.nextInt(9) + 1);
                        int x = 0;
                        for (int i = 0; i < 15; i++) {
                            number += random.nextInt(10);
                        }// i < 16

                        String cvc =  "" + (random.nextInt(900) + 100);
                        String pin1 = "" + (random.nextInt(9000) + 1000);
                        String PIN = "" +  (random.nextInt(9000) + 1000);
                        String pin2 = "" + (random.nextInt(90000) + 10000);
                        String ipNum = "LV" + (random.nextInt(90000) + 10000);
                        NorekinuKarte card = new NorekinuKarte(number, owner, cvc, 0.0, pin1, pin2, PIN, false, ipNum);
                        
                        cards.add(card);

                        JOptionPane.showMessageDialog(
                            null,
                            "Kredītkarte veiksmīgi izveidota!\n"
                            + "Kartes numurs: " + number
                            + "\nCVC: " + cvc
                            + "\nPIN: " + PIN
                            + "\nPIN1: " + pin1
                            + "\nPIN2: " + pin2
                            + "\nĪpašnieka numurs: " + ipNum
                            + "\nĪpašnieks: " + owner
                            + "\nKredītlimits: " + kreditLimits + " EUR"
                            + "\nProcentu likme: " + procentuLikme
                        );
                    }// if owner != null && !owner.trim().isEmpty()

                    break;
                }// case 0 - izveidot jaunu karti
                
                case 1: {
                    String cardNumber = JOptionPane.showInputDialog(
                        null,
                        "Ievadiet savas numuru:"
                    );

                    if (cardNumber != null && !cardNumber.trim().isEmpty()) {
                    	boolean found = false;
                        for (int i = 0; i < cards.size(); i++) {
                            if (cards.get(i).getOwnerNum().equals(cardNumber.trim())) {
                                found = true;
                                
                                if(cards.get(i).getBlocked()) {
                                	JOptionPane.showMessageDialog(null, "Karte ir nobloķeta!", "Kļūda!", JOptionPane.ERROR_MESSAGE);
                                	break;
                                }// if !cards.get(i).getBlocked() - ja nobloķeta
                                
                                String cardPIN1 = JOptionPane.showInputDialog(null, "Ievadiet PIN1:");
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
                                	String cardPIN2 = JOptionPane.showInputDialog(null, "Ievadiet savas kartes PIN2:");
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
                                			JOptionPane.showMessageDialog(null, "Jūsu karte veiksmīgi nobloķēta!", "", JOptionPane.INFORMATION_MESSAGE);
                                			cards.get(i).cardBlock();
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

                    if (!atrasta) {
                        JOptionPane.showMessageDialog(null, "Karte netika atrasta!", "Kļūda!", JOptionPane.ERROR_MESSAGE);
                    }

                    break;
                }// case 1 - kartes metodes

                case 2:{
                    JOptionPane.showMessageDialog(
                        null,
                        "Uz redzēšanos!"
                    );
                    break;
                }// case 2 - iziet
            }// switch "choice" - main menu
        }while (choice != 2 && choice != -1); // do...while{}
    }// main
  }// class
