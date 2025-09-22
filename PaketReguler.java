package com.mycompany.kantorpos.Model;

public class PaketReguler extends Paket {
    private int estimasiHari;

    public PaketReguler(String resi, String pengirim, String penerima, String telepon, 
                        String jenis, String beratPaket, String alamat, 
                        String tanggalPengiriman, String tanggalSampai, 
                        String status, String biayaPaket, int estimasiHari) {
        super(resi, pengirim, penerima, telepon, jenis, beratPaket, alamat, 
              tanggalPengiriman, tanggalSampai, status, biayaPaket);
        this.estimasiHari = estimasiHari;
    }

    public int getEstimasiHari() { return estimasiHari; }
    public void setEstimasiHari(int estimasiHari) { this.estimasiHari = estimasiHari; }

    @Override
    public String infoPaket() {
    return super.infoPaket() + 
           ", [PAKET REGULER] Estimasi Hari: " + estimasiHari;
    }
}
