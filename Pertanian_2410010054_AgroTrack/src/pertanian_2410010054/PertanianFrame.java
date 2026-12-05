package pertanian_2410010054;

import crud.crud;
import java.awt.*;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.JTableHeader;

public class PertanianFrame extends JFrame {
    private final crud db = new crud();
    private final JComboBox<String> cmbTabel = new JComboBox<>(crud.DAFTAR_TABEL.keySet().toArray(String[]::new));
    private final JTextField txtCari = new JTextField();
    private final JPanel pnlIsian = new JPanel(new GridBagLayout());
    private final JTable tblData = new JTable();
    private final JLabel lblPesan = new JLabel(" ");
    private final JLabel lblInfo = new JLabel("0 data");
    private final List<JTextField> isian = new ArrayList<>();
    private crud.Tabel tabelAktif;

    public PertanianFrame() {
        setTitle("Pertanian_2410010054");
        setSize(1040, 620);
        setMinimumSize(new Dimension(900, 520));
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        initComponents();
        gantiTabel();
    }

    private void initComponents() {
        JPanel root = new JPanel(new BorderLayout(10, 10));
        root.setBorder(new EmptyBorder(12, 14, 12, 14));
        root.setBackground(Color.WHITE);
        JPanel atas = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 0));
        atas.setBackground(Color.WHITE);
        JLabel lblTabel = new JLabel("Tabel");
        JLabel lblCari = new JLabel("Cari di semua kolom");
        cmbTabel.setPreferredSize(new Dimension(180, 30));
        txtCari.setPreferredSize(new Dimension(210, 30));
        JButton btnCari = new JButton("Cari");
        JButton btnSemua = new JButton("Tampil Semua");
        atas.add(lblTabel); atas.add(cmbTabel); atas.add(lblCari); atas.add(txtCari); atas.add(btnCari); atas.add(btnSemua);
        root.add(atas, BorderLayout.NORTH);

        JPanel kiri = new JPanel(new BorderLayout(8, 8));
        kiri.setBackground(Color.WHITE);
        kiri.setBorder(BorderFactory.createLineBorder(new Color(205, 205, 205)));
        JScrollPane spIsian = new JScrollPane(pnlIsian);
        spIsian.setBorder(BorderFactory.createEmptyBorder(8, 8, 8, 8));
        kiri.add(spIsian, BorderLayout.CENTER);
        JPanel aksi = new JPanel(new BorderLayout(4, 4));
        aksi.setBackground(Color.WHITE);
        lblPesan.setForeground(new Color(190, 70, 62));
        aksi.add(lblPesan, BorderLayout.NORTH);
        JPanel tombol = new JPanel(new FlowLayout(FlowLayout.LEFT, 6, 0));
        tombol.setBackground(Color.WHITE);
        JButton btnTambah = new JButton("Tambah");
        JButton btnUbah = new JButton("Ubah");
        JButton btnHapus = new JButton("Hapus");
        JButton btnBersihkan = new JButton("Bersihkan");
        tombol.add(btnTambah); tombol.add(btnUbah); tombol.add(btnHapus); tombol.add(btnBersihkan);
        aksi.add(tombol, BorderLayout.CENTER);
        kiri.add(aksi, BorderLayout.SOUTH);

        JPanel kanan = new JPanel(new BorderLayout(4, 4));
        kanan.setBackground(Color.WHITE);
        kanan.setBorder(BorderFactory.createLineBorder(new Color(205, 205, 205)));
        tblData.setRowHeight(28);
        tblData.setShowGrid(false);
        tblData.setIntercellSpacing(new Dimension(0, 1));
        tblData.setSelectionBackground(new Color(215, 235, 219));
        JTableHeader header = tblData.getTableHeader();
        header.setBackground(new Color(22, 63, 52));
        header.setForeground(Color.WHITE);
        header.setPreferredSize(new Dimension(0, 32));
        DefaultTableCellRenderer renderer = new DefaultTableCellRenderer();
        renderer.setHorizontalAlignment(SwingConstants.CENTER);
        tblData.setDefaultRenderer(Object.class, renderer);
        kanan.add(new JScrollPane(tblData), BorderLayout.CENTER);
        kanan.add(lblInfo, BorderLayout.SOUTH);

        JSplitPane tengah = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT, kiri, kanan);
        tengah.setDividerLocation(410);
        tengah.setResizeWeight(0.4);
        tengah.setBorder(null);
        root.add(tengah, BorderLayout.CENTER);
        setContentPane(root);

        cmbTabel.addActionListener(e -> { if (isDisplayable()) gantiTabel(); });
        txtCari.addActionListener(e -> tampilData());
        btnCari.addActionListener(e -> tampilData());
        btnSemua.addActionListener(e -> { txtCari.setText(""); tampilData(); });
        btnTambah.addActionListener(e -> simpanData());
        btnUbah.addActionListener(e -> ubahData());
        btnHapus.addActionListener(e -> hapusData());
        btnBersihkan.addActionListener(e -> bersihkan());
        tblData.getSelectionModel().addListSelectionListener(e -> isiForm());
    }

    private void gantiTabel() {
        tabelAktif = crud.DAFTAR_TABEL.get(cmbTabel.getSelectedItem());
        pnlIsian.removeAll();
        isian.clear();
        for (int i = 0; i < tabelAktif.kolom.length; i++) {
            GridBagConstraints g = new GridBagConstraints();
            g.gridx = 0; g.gridy = i; g.anchor = GridBagConstraints.NORTHWEST; g.fill = GridBagConstraints.HORIZONTAL; g.insets = new Insets(6, 6, 4, 8);
            pnlIsian.add(new JLabel(tabelAktif.kolom[i]), g);
            JTextField txt = new JTextField();
            g.gridx = 1; g.weightx = 1; g.insets = new Insets(6, 0, 4, 6);
            pnlIsian.add(txt, g);
            isian.add(txt);
        }
        GridBagConstraints akhir = new GridBagConstraints();
        akhir.gridx = 0; akhir.gridy = tabelAktif.kolom.length; akhir.gridwidth = 2; akhir.weighty = 1; akhir.fill = GridBagConstraints.VERTICAL;
        pnlIsian.add(Box.createGlue(), akhir);
        pnlIsian.revalidate(); pnlIsian.repaint();
        lblPesan.setText(" ");
        tampilData();
    }

    private String[] nilai() {
        String[] nilai = new String[isian.size()];
        for (int i = 0; i < isian.size(); i++) nilai[i] = isian.get(i).getText().trim();
        return nilai;
    }

    private void tampilData() {
        if (!db.tersambung()) { lblPesan.setText("Tidak terhubung ke database"); return; }
        try { tblData.setModel(db.ambilData(tabelAktif, txtCari.getText())); lblInfo.setText(tblData.getRowCount() + " data"); }
        catch (SQLException e) { tampilError(e); }
    }

    private void simpanData() {
        try { String[] data = nilai(); boolean duplikat = db.adaDuplikasi(tabelAktif, data, null); db.simpan(tabelAktif, data); notifikasi(duplikat ? "Data berhasil ditambahkan, tetapi terdeteksi duplikasi. Data tetap disimpan." : "Data berhasil ditambahkan.", duplikat); bersihkan(); tampilData(); }
        catch (Exception e) { tampilError(e); }
    }

    private void ubahData() {
        try { String[] data = nilai(); boolean duplikat = db.adaDuplikasi(tabelAktif, data, data[0]); db.ubah(tabelAktif, data); notifikasi(duplikat ? "Data berhasil diubah, tetapi terdeteksi duplikasi. Data tetap disimpan." : "Data berhasil diubah.", duplikat); bersihkan(); tampilData(); }
        catch (Exception e) { tampilError(e); }
    }

    private void hapusData() {
        try { db.hapus(tabelAktif, isian.get(0).getText()); notifikasi("Data berhasil dihapus.", false); bersihkan(); tampilData(); }
        catch (Exception e) { tampilError(e); }
    }

    private void isiForm() {
        int baris = tblData.getSelectedRow();
        if (baris < 0) return;
        int modelBaris = tblData.convertRowIndexToModel(baris);
        for (int i = 0; i < isian.size(); i++) isian.get(i).setText(String.valueOf(tblData.getModel().getValueAt(modelBaris, i)));
    }

    private void bersihkan() { for (JTextField txt : isian) txt.setText(""); tblData.clearSelection(); }
    private void notifikasi(String teks, boolean duplikat) { lblPesan.setText(teks); JOptionPane.showMessageDialog(this, teks, "AgroTrack", duplikat ? JOptionPane.WARNING_MESSAGE : JOptionPane.INFORMATION_MESSAGE); }
    private void tampilError(Exception e) { lblPesan.setText(e.getMessage()); JOptionPane.showMessageDialog(this, e.getMessage(), "Kesalahan", JOptionPane.ERROR_MESSAGE); }
}
