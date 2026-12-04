package Quiz;

import java.awt.Font;
import java.util.Random;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;

public class Pertemuan8 extends JFrame {

    private int skorPlayer = 0;
    private int skorComputer = 0;
    private final String[] pilihan = {"BATU", "GUNTING", "KERTAS"};
    private final Random random = new Random();

    private JLabel lblSkor;
    private JLabel lblPilihanPlayer;
    private JLabel lblPilihanComputer;
    private JLabel lblHasil;

    public Pertemuan8() {
        setTitle("Batu Gunting Kertas");
        setSize(450, 330);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(null); // layout absolute

        Font bold = new Font("Tahoma", Font.BOLD, 13);

        JLabel judul = new JLabel("SKOR", SwingConstants.CENTER);
        judul.setFont(bold);
        judul.setBounds(150, 15, 150, 20);
        add(judul);

        lblSkor = new JLabel("0   -   0", SwingConstants.CENTER);
        lblSkor.setFont(bold);
        lblSkor.setBounds(150, 38, 150, 20);
        add(lblSkor);

        JLabel lblPlayer = new JLabel("PLAYER");
        lblPlayer.setFont(bold);
        lblPlayer.setBounds(20, 65, 100, 20);
        add(lblPlayer);

        JLabel lblComputer = new JLabel("COMPUTER", SwingConstants.RIGHT);
        lblComputer.setFont(bold);
        lblComputer.setBounds(320, 65, 100, 20);
        add(lblComputer);

        // Tombol pilihan player
        add(buatTombol("BATU", 20, 95));
        add(buatTombol("GUNTING", 20, 150));
        add(buatTombol("KERTAS", 20, 205));

        // Pilihan yang dipilih tiap pihak
        lblPilihanPlayer = new JLabel("-", SwingConstants.CENTER);
        lblPilihanPlayer.setBounds(150, 120, 80, 20);
        add(lblPilihanPlayer);

        lblPilihanComputer = new JLabel("-", SwingConstants.CENTER);
        lblPilihanComputer.setBounds(320, 120, 100, 20);
        add(lblPilihanComputer);

        // Hasil ronde
        lblHasil = new JLabel("Silakan pilih!", SwingConstants.CENTER);
        lblHasil.setFont(bold);
        lblHasil.setBounds(130, 170, 190, 25);
        add(lblHasil);
    }

    private JButton buatTombol(String teks, int x, int y) {
        JButton btn = new JButton(teks);
        btn.setBounds(x, y, 100, 25);
        btn.addActionListener(e -> mainkan(teks));
        return btn;
    }

    private void mainkan(String player) {
        String komputer = pilihan[random.nextInt(3)];
        lblPilihanPlayer.setText(player);
        lblPilihanComputer.setText(komputer);

        if (player.equals(komputer)) {
            lblHasil.setText("SERI!");
        } else if ((player.equals("BATU") && komputer.equals("GUNTING"))
                || (player.equals("GUNTING") && komputer.equals("KERTAS"))
                || (player.equals("KERTAS") && komputer.equals("BATU"))) {
            skorPlayer++;
            lblHasil.setText("KAMU MENANG!");
        } else {
            skorComputer++;
            lblHasil.setText("KOMPUTER MENANG!");
        }
        lblSkor.setText(skorPlayer + "   -   " + skorComputer);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Pertemuan8().setVisible(true));
    }
}