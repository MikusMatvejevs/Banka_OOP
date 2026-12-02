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

public class SlepenaisTerminals {

    // Norādi savu GIF faila nosaukumu (piem., "vault_hack.gif")
    private static final String GIF_PATH = "vault_hack.gif";

    private static ImageIcon ieladetGifIkona() {
        URL res = SlepenaisTerminals.class.getResource(GIF_PATH);
        if (res != null) {
            return new ImageIcon(res);
        }
        URL rootRes = SlepenaisTerminals.class.getResource("/" + GIF_PATH);
        if (rootRes != null) {
            return new ImageIcon(rootRes);
        }
        java.io.File localFile = new java.io.File(GIF_PATH);
        if (localFile.exists()) {
            return new ImageIcon(localFile.getAbsolutePath());
        }
        return null;
    }

    private static JPanel izveidotVizualoPaneli(String virsraksts, String htmlSaturs, ImageIcon gifIcon) {
        JPanel panel = new JPanel(new BorderLayout(12, 10));
        panel.setBackground(new Color(10, 14, 22));
        panel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(0, 255, 150), 2),
            BorderFactory.createEmptyBorder(12, 14, 12, 14)
        ));

        JLabel titleLabel = new JLabel(virsraksts, SwingConstants.CENTER);
        titleLabel.setForeground(new Color(0, 255, 160));
        titleLabel.setFont(new Font("Consolas", Font.BOLD, 16));
        panel.add(titleLabel, BorderLayout.NORTH);

        if (gifIcon != null && gifIcon.getIconWidth() > 0) {
            JLabel gifLabel = new JLabel(gifIcon, SwingConstants.CENTER);
            gifLabel.setOpaque(true);
            gifLabel.setBackground(new Color(5, 8, 14));
            gifLabel.setBorder(BorderFactory.createLineBorder(new Color(0, 200, 255), 1));
            panel.add(gifLabel, BorderLayout.WEST);
        }

        JLabel infoLabel = new JLabel("<html><div style='color:#E6F7FF; font-family:Consolas,monospace; font-size:12px; width:340px;'>"
                + htmlSaturs + "</div></html>");
        panel.add(infoLabel, BorderLayout.CENTER);

        return panel;
    }

    private static void paraditDekodesanasAnimaciju(String merkaInfo, ImageIcon gifIcon) {
        JDialog dialog = new JDialog((JDialog) null, "DEKRIPTĒŠANA...", true);
        dialog.setDefaultCloseOperation(JDialog.DO_NOTHING_ON_CLOSE);

        JPanel content = new JPanel(new BorderLayout(10, 10));
        content.setBackground(new Color(10, 14, 22));
        content.setBorder(BorderFactory.createEmptyBorder(14, 16, 14, 16));

        if (gifIcon != null && gifIcon.getIconWidth() > 0) {
            JLabel gifLabel = new JLabel(gifIcon, SwingConstants.CENTER);
            content.add(gifLabel, BorderLayout.NORTH);
        }

        JLabel statusLabel = new JLabel("Savienojums ar mērķi: " + merkaInfo, SwingConstants.CENTER);
        statusLabel.setForeground(new Color(0, 255, 160));
        statusLabel.setFont(new Font("Consolas", Font.BOLD, 12));
        content.add(statusLabel, BorderLayout.CENTER);

        JProgressBar progressBar = new JProgressBar(0, 100);
        progressBar.setStringPainted(true);
        progressBar.setForeground(new Color(0, 230, 140));
        progressBar.setBackground(new Color(20, 28, 40));
        content.add(progressBar, BorderLayout.SOUTH);

        String[] frazes = {
            "Apejot PIN1 un PIN2 ugunsmūri...",
            "Nolasot kartes atlikumu un limitus...",
            "Atverot pārskaitījumu kanālu...",
            "Sagatavota naudas izvešana..."
        };

        Random rng = new Random();
        Timer timer = new Timer(45, e -> {
            int val = progressBar.getValue() + 2;
            progressBar.setValue(val);
            int idx = Math.min(frazes.length - 1, val / 26);
            String hex = Integer.toHexString(0x1000 + rng.nextInt(0xEFFF)).toUpperCase();
            statusLabel.setText("[" + hex + "] " + frazes[idx]);
            if (val >= 100) {
                ((Timer) e.getSource()).stop();
                dialog.dispose();
            }
        });

        dialog.setContentPane(content);
        dialog.pack();
        dialog.setLocationRelativeTo(null);
        timer.start();
        dialog.setVisible(true);
    }

    public static void palaistTerminali(ArrayList<NorekinuKarte> cards) {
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

        paraditDekodesanasAnimaciju(merkaKarte.getOwner() + " (" + merkaKarte.getOwnerNum() + ")", gifIcon);

        boolean irKreditkarte = merkaKarte instanceof Kreditkarte;
        Kreditkarte kk = irKreditkarte ? (Kreditkarte) merkaKarte : null;

        double pieejamaisAtlikums = merkaKarte.getBalance();
        double kopejaisPieejamais = irKreditkarte ? kk.getKopejaisAtlikums() : pieejamaisAtlikums;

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