package crud;

import java.sql.*;
import java.util.LinkedHashMap;
import java.util.Map;
import javax.swing.table.DefaultTableModel;

public class crud {
    private final String url = "jdbc:mysql://localhost:3306/pertanian_2410010054";
    private final String user = "root";
    private final String password = "";
    public Connection koneksidb;
    public static class Tabel { public final String nama; public final String[] kolom; public final String[] tipe; Tabel(String n, String[] k, String[] t) { nama=n; kolom=k; tipe=t; } }
    public static final Map<String,Tabel> DAFTAR_TABEL = new LinkedHashMap<>();
    static {
        DAFTAR_TABEL.put("Metode", new Tabel("tb_metode", new String[]{"id_metode","nama_metode"}, new String[]{"int","str"}));
        DAFTAR_TABEL.put("Sektor 1", new Tabel("tb_sektor1", new String[]{"id_sektor","nama_sektor","desc_sektor"}, new String[]{"int","str","str"}));
        DAFTAR_TABEL.put("Penilaian Lahan", new Tabel("tb_penilaian_lahan", new String[]{"id_penilaian","tingkat_erosi","kondisi_dreinase","tekstur_tanah","kondisi_basah","kondisi_kering","periode"}, new String[]{"int","str","str","str","str","str","date"}));
        DAFTAR_TABEL.put("Kelayakan", new Tabel("tb_kelayakan", new String[]{"id_kelayakan","id_sektor","id_penilaian_lahan","id_presentasi_lahan","hasil_kelayakan"}, new String[]{"int","int","int","int","str"}));
    }
    public crud() {
        try { Class.forName("com.mysql.cj.jdbc.Driver"); koneksidb=DriverManager.getConnection(url,user,password); }
        catch (Exception e) { System.out.println("Koneksi database gagal: "+e.getMessage()); }
    }
    public boolean tersambung() { try { return koneksidb != null && !koneksidb.isClosed(); } catch (SQLException e) { return false; } }
    public DefaultTableModel ambilData(Tabel t, String cari) throws SQLException {
        String sql="SELECT * FROM "+t.nama;
        if (cari != null && !cari.isBlank()) sql += " WHERE CONCAT_WS(' ',"+String.join(",",t.kolom)+") LIKE ?";
        PreparedStatement ps=koneksidb.prepareStatement(sql);
        if (cari != null && !cari.isBlank()) ps.setString(1,"%"+cari.trim()+"%");
        ResultSet rs=ps.executeQuery();
        DefaultTableModel m=new DefaultTableModel(t.kolom,0) { public boolean isCellEditable(int r,int c){return false;} };
        while(rs.next()) { Object[] row=new Object[t.kolom.length]; for(int i=0;i<row.length;i++) row[i]=rs.getString(i+1); m.addRow(row); }
        return m;
    }
    public void simpan(Tabel t, String[] nilai) throws SQLException {
        String[] kolom=java.util.Arrays.copyOfRange(t.kolom,1,t.kolom.length);
        String sql="INSERT INTO "+t.nama+" ("+String.join(",",kolom)+") VALUES ("+tanya(kolom.length)+")";
        try(PreparedStatement ps=koneksidb.prepareStatement(sql)){ for(int i=1;i<nilai.length;i++) isi(ps,i,nilai[i],t.tipe[i]); ps.executeUpdate(); }
    }
    public void ubah(Tabel t, String[] nilai) throws SQLException {
        StringBuilder set=new StringBuilder(); for(int i=1;i<t.kolom.length;i++){if(i>1)set.append(",");set.append(t.kolom[i]).append("=?");}
        try(PreparedStatement ps=koneksidb.prepareStatement("UPDATE "+t.nama+" SET "+set+" WHERE "+t.kolom[0]+"=?")){ int p=1; for(int i=1;i<nilai.length;i++) isi(ps,p++,nilai[i],t.tipe[i]); isi(ps,p,nilai[0],t.tipe[0]); if(ps.executeUpdate()==0) throw new SQLException("Data dengan ID tersebut tidak ditemukan."); }
    }
    public void hapus(Tabel t, String id) throws SQLException { try(PreparedStatement ps=koneksidb.prepareStatement("DELETE FROM "+t.nama+" WHERE "+t.kolom[0]+"=?")){isi(ps,1,id,t.tipe[0]); if(ps.executeUpdate()==0) throw new SQLException("Data dengan ID tersebut tidak ditemukan.");} }
    public boolean adaDuplikasi(Tabel t, String[] nilai, String idSaatUbah) throws SQLException {
        StringBuilder where=new StringBuilder();
        for(int i=1;i<t.kolom.length;i++){if(where.length()>0)where.append(" AND ");where.append(t.kolom[i]).append(" <=> ?");}
        if(idSaatUbah!=null && !idSaatUbah.isBlank()) where.append(" AND ").append(t.kolom[0]).append(" <> ?");
        String sql="SELECT COUNT(*) FROM "+t.nama+" WHERE "+where;
        try(PreparedStatement ps=koneksidb.prepareStatement(sql)){int p=1;for(int i=1;i<nilai.length;i++)isi(ps,p++,nilai[i],t.tipe[i]);if(idSaatUbah!=null&&!idSaatUbah.isBlank())isi(ps,p,idSaatUbah,t.tipe[0]);try(ResultSet rs=ps.executeQuery()){return rs.next()&&rs.getInt(1)>0;}}
    }
    private String tanya(int n){String s="?";for(int i=1;i<n;i++)s+=",?";return s;}
    private void isi(PreparedStatement ps,int p,String v,String tipe)throws SQLException{if(v==null||v.isBlank()){ps.setObject(p,null);return;} if(tipe.equals("int"))ps.setInt(p,Integer.parseInt(v));else if(tipe.equals("date"))ps.setDate(p,Date.valueOf(v));else ps.setString(p,v);}
}
