package com.mycompany.aplikasikasirtoko1;

public class ProdukTokoo {
    private String namaBarang;
    private double harga;

    // Constructor
    public ProdukTokoo(String namaBarang, double harga) {
        this.namaBarang = namaBarang;
        setHarga(harga); // pakai setter agar validasi tetap jalan
    }

    // Getter
    public String getNamaBarang() {
        return namaBarang;
    }

    public double getHarga() {
        return harga;
    }

    // Setter dengan validasi (mencegah manipulasi ilegal)
    public void setNamaBarang(String namaBarang) {
        if (namaBarang != null && !namaBarang.isEmpty()) {
            this.namaBarang = namaBarang;
        } else {
            System.out.println("Nama barang tidak valid!");
        }
    }

    public void setHarga(double harga) {
        if (harga > 0) {
            this.harga = harga;
        } else {
            System.out.println("Harga tidak boleh negatif atau nol!");
        }
    }
}