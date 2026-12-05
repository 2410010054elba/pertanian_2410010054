package pertanian_2410010054;

import crud.crud;
import java.awt.*;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class FrameTabel extends JFrame {
    protected final crud db = new crud();
    protected final crud.Tabel tabelAktif;
    protected final List<JTextField> field = new ArrayList<>();
    protected final JPanel panelForm = new JPanel(new GridLayout(0, 2, 6, 6));
    protected final JTable tabel = new JTable();
    protected final JLabel pesan = new JLabel(" ");

    public FrameTabel(String judul, String namaTabel) {
        tabelAktif = crud.DAFTAR_TABEL.get(namaTabel);
        setTitle(judul);
        setSize(850, 520);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        buatTampilan();
        buatForm();
        tampilData();
    }

    private void buatTampilan() {
        JPanel atas = new JPanel(new BorderLayout());
        atas.add(new JLabel("  " + tabelAktif.nama, JLabel.LEFT), BorderLayout.WEST);
        atas.setBorder(BorderFactory.createEmptyBorder(8, 8, 8, 8));
        add(atas, BorderLayout.NORTH);
        panelForm.setBorder(BorderFactory.createTitledBorder("Data"));
        JPanel kiri = new JPanel(new BorderLayout(8, 8));
        kiri.setBorder(BorderFactory.createEmptyBorder(8, 8, 8, 4));
        kiri.add(panelForm, BorderLayout.CENTER);
        JPanel bawah = new JPanel(new BorderLayout());
        pesan.setForeground(new Color(190, 70, 62));
        bawah.add(pesan, BorderLayout.NORTH);
        JPanel tombol = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JButton simpan = new JButton("Simpan");
        JButton ubah = new JButton("Ubah");
        JButton hapus = new JButton("Hapus");
        JButton bersihkan = new JButton("Bersihkan");
        tombol.add(simpan); tombol.add(ubah); tombol.add(hapus); tombol.add(bersihkan);
        bawah.add(tombol, BorderLayout.CENTER);
        kiri.add(bawah, BorderLayout.SOUTH);
        add(kiri, BorderLayout.WEST);
        JScrollPane scroll = new JScrollPane(tabel);
        tabel.setAutoCreateRowSorter(true);
        tabel.setRowHeight(26);
        add(scroll, BorderLayout.CENTER);
        simpan.addActionListener(e -> simpanData());
        ubah.addActionListener(e -> ubahData());
        hapus.addActionListener(e -> hapusData());
        bersihkan.addActionListener(e -> bersihkan());
        tabel.getSelectionModel().addListSelectionListener(e -> isiForm());
    }

    private void buatForm() {
        for (String kolom : tabelAktif.kolom) {
            panelForm.add(new JLabel(kolom));
            JTextField txt = new JTextField();
            panelForm.add(txt);
            field.add(txt);
        }
    }

    private String[] nilai() {
        String[] nilai = new String[field.size()];
        for (int i = 0; i < field.size(); i++) nilai[i] = field.get(i).getText().trim();
        return nilai;
    }

    private void tampilData() {
        if (!db.tersambung()) { pesan.setText("Database tidak terhubung"); return; }
        try { tabel.setModel(db.ambilData(tabelAktif, "")); } catch (SQLException e) { tampilError(e); }
    }

    private void simpanData() {
        try {
            String[] data = nilai();
            boolean duplikat = db.adaDuplikasi(tabelAktif, data, null);
            db.simpan(tabelAktif, data);
            tampilPesan(duplikat ? "Data disimpan, tetapi terdeteksi duplikasi." : "Data berhasil disimpan.", duplikat ? JOptionPane.WARNING_MESSAGE : JOptionPane.INFORMATION_MESSAGE);
            bersihkan(); tampilData();
        } catch (Exception e) { tampilError(e); }
    }

    private void ubahData() {
        try {
            String[] data = nilai();
            boolean duplikat = db.adaDuplikasi(tabelAktif, data, data[0]);
            db.ubah(tabelAktif, data);
            tampilPesan(duplikat ? "Data diubah, tetapi terdeteksi duplikasi." : "Data berhasil diubah.", duplikat ? JOptionPane.WARNING_MESSAGE : JOptionPane.INFORMATION_MESSAGE);
            bersihkan(); tampilData();
        } catch (Exception e) { tampilError(e); }
    }

    private void hapusData() {
        try {
            db.hapus(tabelAktif, field.get(0).getText());
            tampilPesan("Data berhasil dihapus.", JOptionPane.INFORMATION_MESSAGE);
            bersihkan(); tampilData();
        } catch (Exception e) { tampilError(e); }
    }

    private void isiForm() {
        int baris = tabel.getSelectedRow();
        if (baris < 0) return;
        int modelBaris = tabel.convertRowIndexToModel(baris);
        for (int i = 0; i < field.size(); i++) field.get(i).setText(String.valueOf(tabel.getModel().getValueAt(modelBaris, i)));
    }

    protected void bersihkan() { for (JTextField txt : field) txt.setText(""); tabel.clearSelection(); }

    private void tampilPesan(String teks, int tipe) { pesan.setText(teks); JOptionPane.showMessageDialog(this, teks, "AgroTrack", tipe); }
    private void tampilError(Exception e) { pesan.setText(e.getMessage()); JOptionPane.showMessageDialog(this, e.getMessage(), "Kesalahan", JOptionPane.ERROR_MESSAGE); }
}
