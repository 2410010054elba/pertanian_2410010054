package pertanian_2410010054;

import java.awt.GridLayout;
import javax.swing.*;

public class frameUtama extends JFrame {
    public frameUtama() {
        setTitle("AgroTrack - Menu Utama");
        setSize(420, 260);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        add(new JLabel("Sistem Penilaian Kelayakan Lahan", JLabel.CENTER), "North");
        JPanel panel = new JPanel(new GridLayout(2, 2, 8, 8));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        tombol(panel, "Data Metode", () -> new frameMetode().setVisible(true));
        tombol(panel, "Data Sektor 1", () -> new frameSektor1().setVisible(true));
        tombol(panel, "Data Penilaian Lahan", () -> new framePenilaian().setVisible(true));
        tombol(panel, "Data Kelayakan", () -> new frameKelayakan().setVisible(true));
        add(panel, "Center");
    }

    private void tombol(JPanel panel, String nama, Runnable aksi) {
        JButton button = new JButton(nama);
        button.addActionListener(e -> aksi.run());
        panel.add(button);
    }
}
