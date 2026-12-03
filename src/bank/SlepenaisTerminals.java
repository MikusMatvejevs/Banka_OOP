package bank;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;
import java.net.URL;
import java.util.ArrayList;
import java.util.Random;
import javax.swing.BorderFactory;
import javax.swing.ImageIcon;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JProgressBar;
import javax.swing.SwingConstants;
import javax.swing.Timer;

// SlepenaisTerminalis ar esošajām kartēm (NorekinuKarte un Kreditkarte)
public class SlepenaisTerminals {

    // GIF faila nosaukums, kas tiks izmantots kā vizuāls elements logā
    private static final String GIF_PATH = "vault_hack.gif";

    // Ielādē animēto GIF failu no classpath resursiem vai lokālās mapes
    private static ImageIcon ieladetGifIkona() {
        // Vispirms meklē blakus klasei (piem., src/bank/vault_hack.gif)
        URL res = SlepenaisTerminals.class.getResource(GIF_PATH);
        if (res != null) {
            return new ImageIcon(res);
        }
        // Tad meklē resursu saknes mapē
        URL rootRes = SlepenaisTerminals.class.getResource("/" + GIF_PATH);
        if (rootRes != null) {
            return new ImageIcon(rootRes);
        }
        // Visbeidzot pārbauda, vai fails atrodas darba mapē
        java.io.File localFile = new java.io.File(GIF_PATH);
        if (localFile.exists()) {
            return new ImageIcon(localFile.getAbsolutePath());
        }
        // Ja GIF nav atrasts, atgriež null — logs joprojām strādās bez attēla
        return null;
    }

    // Izveido tumšu vizuālu paneli ar neona apmali, GIF attēlu un HTML formatētu tekstu
    private static JPanel izveidotVizualoPaneli(String virsraksts, String htmlSaturs, ImageIcon gifIcon) {
        JPanel panel = new JPanel(new BorderLayout(12, 10));
        panel.setBackground(new Color(10, 14, 22));
        panel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(0, 255, 150), 2),
            BorderFactory.createEmptyBorder(12, 14, 12, 14)
        ));

        // Augšējais virsraksts
        JLabel titleLabel = new JLabel(virsraksts, SwingConstants.CENTER);
        // Iestata teksta krāsu uz spilgti zaļu RGB
        titleLabel.setForeground(new Color(0, 255, 160));
        titleLabel.setFont(new Font("Consolas", Font.BOLD, 16));
        panel.add(titleLabel, BorderLayout.NORTH);

        // Kreiso pusi aizņem animētais GIF, ja tas ir pieejams
        if (gifIcon != null && gifIcon.getIconWidth() > 0) {
        	// Izveido label komponentu, kurā attēlos GIF
            JLabel gifLabel = new JLabel(gifIcon, SwingConstants.CENTER);
            gifLabel.setOpaque(true);
            gifLabel.setBackground(new Color(5, 8, 14));
            // Uzzīmē 1 px biezā (zilganzaļā) apmali ap attēla bloku
            gifLabel.setBorder(BorderFactory.createLineBorder(new Color(0, 200, 255), 1));
            panel.add(gifLabel, BorderLayout.WEST);
        }

        // Centrālajā daļā izvieto HTML tekstu ar fiksētu platumu ērtai lasīšanai
        JLabel infoLabel = new JLabel("<html><div style='color:#E6F7FF; font-family:Consolas,monospace; font-size:12px; width:340px;'>"
                + htmlSaturs + "</div></html>");
        panel.add(infoLabel, BorderLayout.CENTER);

        return panel;
    }

    // Parāda modālu "dekrptēšanas" logu ar progresa joslu un mainīgām frāzēm
    private static void paraditDekodesanasAnimaciju(String merkaInfo, ImageIcon gifIcon) {
        JDialog dialog = new JDialog((JDialog) null, "DEKRIPTĒŠANA...", true);
        dialog.setDefaultCloseOperation(JDialog.DO_NOTHING_ON_CLOSE);

        JPanel content = new JPanel(new BorderLayout(10, 10));
        content.setBackground(new Color(10, 14, 22));
        content.setBorder(BorderFactory.createEmptyBorder(14, 16, 14, 16));

        // Ja ir GIF, parāda to loga augšdaļā
        if (gifIcon != null && gifIcon.getIconWidth() > 0) {
            JLabel gifLabel = new JLabel(gifIcon, SwingConstants.CENTER);
            content.add(gifLabel, BorderLayout.NORTH);
        }

        // Statusa teksts ar mērķa informāciju
        JLabel statusLabel = new JLabel("Savienojums ar mērķi: " + merkaInfo, SwingConstants.CENTER);
        statusLabel.setForeground(new Color(0, 255, 160));
        statusLabel.setFont(new Font("Consolas", Font.BOLD, 12));
        content.add(statusLabel, BorderLayout.CENTER);

        // Progresa josla no 0 līdz 100%
        JProgressBar progressBar = new JProgressBar(0, 100);
        progressBar.setStringPainted(true);
        progressBar.setForeground(new Color(0, 230, 140));
        progressBar.setBackground(new Color(20, 28, 40));
        content.add(progressBar, BorderLayout.SOUTH);

        // Soļu paziņojumi animācijas gaitā
        String[] frazes = {
            "Apejot PIN1 un PIN2 ugunsmūri...",
            "Nolasot kartes atlikumu un limitus...",
            "Atverot pārskaitījumu kanālu...",
            "Sagatavota naudas izvešana..."
        };

        Random rng = new Random();
        // Taimeris atjaunina progresu ik pēc 45 ms, līdz sasniedz 100%
        Timer timer = new Timer(45, e -> {
            int val = progressBar.getValue() + 2;
            // Atjaunina vizuālo progresa joslu
            progressBar.setValue(val);
            // Sadala 0–100% diapazonu pa visām frāzēm masīvā
            int idx = Math.min(frazes.length - 1, val / 26);
            // Ģenerē nejaušu 4 ciparu heksadecimālo kodu termināļa efektam
            String hex = Integer.toHexString(0x1000 + rng.nextInt(0xEFFF)).toUpperCase();
            statusLabel.setText("[" + hex + "] " + frazes[idx]);
            // Kad progress sasniedz 100, aptur taimeri un aizver dialoga logu
            if (val >= 100) {
                ((Timer) e.getSource()).stop();
                dialog.dispose();
            }
        });
        // Ieliek sagatavoto content paneli iekšā dialog logā kā tā galveno saturu
        dialog.setContentPane(content);
        // Automātiski pielāgo loga izmēru tā, lai tajā ērti ietilptu visi elementi
        dialog.pack();
        // Novieto logu tieši ekrāna centrā
        dialog.setLocationRelativeTo(null);
        timer.start();
        dialog.setVisible(true);
    }

    // Galvenā slepenā termināļa metode, kas strādā ar karšu sarakstu no Banka.java
    public static void palaistTerminali(ArrayList<NorekinuKarte> cards) {
        // Pārbauda, vai sarakstā vispār ir kāda karte
        if (cards == null || cards.isEmpty()) {
            JOptionPane.showMessageDialog(
                null,
                "Sistēmā nav nevienas kartes!",
                "Terminālis",
                JOptionPane.WARNING_MESSAGE
            );
            return;
        }

        ImageIcon gifIcon = ieladetGifIkona();

        // Sagatavo pieejamo karšu sarakstu (īpašnieka nr., vārds, tips, atlikums)
        StringBuilder sarakstsHtml = new StringBuilder();
        for (int i = 0; i < cards.size(); i++) {
            NorekinuKarte c = cards.get(i);
            String tips = (c instanceof Kreditkarte) ? "Kredītkarte" : "Norēķinu karte";
            sarakstsHtml.append("• <b>")
                .append(c.getOwnerNum())
                .append("</b> — ").append(c.getOwner())
                .append(" (").append(tips).append(", <b>")
                .append(String.format("%.2f", c.getBalance())).append(" EUR</b>)<br>");
        }

        // Mērķa kartes izvēles logs
        JPanel atlasesPanelis = izveidotVizualoPaneli(
            "⚡ VAULT BREACH PROTOCOL ⚡",
            "<b>Pieejamie mērķi sistēmā:</b><br>" + sarakstsHtml
            + "<br>Ievadi mērķa <b>Īpašnieka numuru</b> (piem., LV12345) vai <b>Kartes numuru</b>:",
            gifIcon
        );

        String merkaIevade = JOptionPane.showInputDialog(null, atlasesPanelis, "Slepenais terminālis", JOptionPane.PLAIN_MESSAGE);
        if (merkaIevade == null || merkaIevade.trim().isEmpty()) {
            return;
        }

        // Meklē karti pēc īpašnieka numura vai kartes numura
        String meklet = merkaIevade.trim();
        NorekinuKarte merkaKarte = null;
        for (NorekinuKarte c : cards) {
            if (c.getOwnerNum().equalsIgnoreCase(meklet) || c.getNumber().equals(meklet)) {
                merkaKarte = c;
                break;
            }
        }

        if (merkaKarte == null) {
            JOptionPane.showMessageDialog(null, "Mērķa karte netika atrasta!", "Kļūda", JOptionPane.ERROR_MESSAGE);
            return;
        }

        // Palaiž vizuālo dekodēšanas animāciju pirms naudas izvešanas
        paraditDekodesanasAnimaciju(merkaKarte.getOwner() + " (" + merkaKarte.getOwnerNum() + ")", gifIcon);

        // Nosaka, vai mērķa karte ir Kreditkarte apakšklase
        boolean irKreditkarte = merkaKarte instanceof Kreditkarte;
        Kreditkarte kk = irKreditkarte ? (Kreditkarte) merkaKarte : null;

        double pieejamaisAtlikums = merkaKarte.getBalance();
        double kopejaisPieejamais = irKreditkarte ? kk.getKopejaisAtlikums() : pieejamaisAtlikums;

        // Parāda kartes datus un pieprasa nozogamo summu
        String infoBloks = "<b>Mērķis:</b> " + merkaKarte.getOwner() + "<br>"
                + "<b>Tips:</b> " + (irKreditkarte ? "Kredītkarte" : "Norēķinu karte") + "<br>"
                + "<b>Kartes nr.:</b> " + merkaKarte.getNumber() + "<br>"
                + "<b>Īpašnieka nr.:</b> " + merkaKarte.getOwnerNum() + "<br>"
                + "<b>Pieejamais atlikums:</b> <span style='color:#00FF96;'>"
                + String.format("%.2f", pieejamaisAtlikums) + " EUR</span><br>"
                + (irKreditkarte
                    ? "<b>Kredītlimits:</b> " + String.format("%.2f", kk.getKreditLimits()) + " EUR<br>"
                      + "<b>Kopā ar kredītu:</b> " + String.format("%.2f", kopejaisPieejamais) + " EUR<br>"
                    : "")
                + "<br>Cik <b>EUR</b> vēlies nozagt?";

        JPanel summasPanelis = izveidotVizualoPaneli(
            "🔓 PIEKĻUVE IEGŪTA 🔓",
            infoBloks,
            gifIcon
        );

        String summasTeksts = JOptionPane.showInputDialog(null, summasPanelis, "Naudas izvešana", JOptionPane.PLAIN_MESSAGE);
        if (summasTeksts == null || summasTeksts.trim().isEmpty()) {
            return;
        }

        // Pārveido ievadīto summu uz double (atbalsta gan punktu, gan komatu)
        double summa;
        try {
            summa = Double.parseDouble(summasTeksts.trim().replace(",", "."));
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "Nederīga summa!", "Kļūda", JOptionPane.ERROR_MESSAGE);
            return;
        }

        if (summa <= 0) {
            JOptionPane.showMessageDialog(null, "Summai jābūt lielākai par 0!", "Kļūda", JOptionPane.ERROR_MESSAGE);
            return;
        }

        // Izpilda naudas noņemšanu: vispirms no parastā atlikuma, bet kredītkartei — arī no kredītlimita
        boolean izdevas = false;
        String izmantotaisAvots = "Konta atlikums";

        if (summa <= pieejamaisAtlikums) {
            izdevas = merkaKarte.withdrawMoney(summa);
        } else if (irKreditkarte && summa <= kopejaisPieejamais) {
            izdevas = kk.izmantotKreditu(summa);
            izmantotaisAvots = "Konta atlikums + kredītlimits";
        } else {
            JOptionPane.showMessageDialog(
                null,
                "Nepietiek līdzekļu! Pieejams: " + String.format("%.2f", kopejaisPieejamais) + " EUR",
                "Neizdevās",
                JOptionPane.ERROR_MESSAGE
            );
            return;
        }

        // Ja nauda veiksmīgi noņemta, parāda gala rezultātu
        if (izdevas) {
            String rezultataHtml = "<b>Nozagts:</b> <span style='color:#00FF96;'>"
                    + String.format("%.2f", summa) + " EUR</span><br>"
                    + "<b>Avots:</b> " + izmantotaisAvots + "<br>"
                    + "<b>Mērķa īpašnieks:</b> " + merkaKarte.getOwner() + "<br>"
                    + "<b>Jaunais kartes atlikums:</b> " + String.format("%.2f", merkaKarte.getBalance()) + " EUR"
                    + (irKreditkarte
                        ? "<br><b>Atlikušais kredītlimits:</b> " + String.format("%.2f", kk.getKreditLimits()) + " EUR"
                        : "");

            JPanel rezultataPanelis = izveidotVizualoPaneli(
                "💰 OPERĀCIJA PABEIGTA 💰",
                rezultataHtml,
                gifIcon
            );

            JOptionPane.showMessageDialog(null, rezultataPanelis, "Rezultāts", JOptionPane.PLAIN_MESSAGE);
        }
    }
}