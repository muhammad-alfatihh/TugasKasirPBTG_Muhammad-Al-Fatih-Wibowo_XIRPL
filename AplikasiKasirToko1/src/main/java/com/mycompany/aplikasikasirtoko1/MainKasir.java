package com.mycompany.aplikasikasirtoko1;

public class MainKasir {
    public static void main(String[] args) {

        // === Uji Enkapsulasi ===
        System.out.println("=== DATA PRODUK ===");
        ProdukTokoo produk1 = new ProdukTokoo("Indomie Goreng", 3500);
        System.out.println("Nama Barang : " + produk1.getNamaBarang());
        System.out.println("Harga       : Rp" + produk1.getHarga());

        // Uji validasi setter
        produk1.setHarga(-1000); // harus ditolak
        System.out.println("Harga setelah percobaan manipulasi ilegal: Rp" + produk1.getHarga());

        System.out.println("\n=== TRANSAKSI BIASA ===");
        Transaksi transaksiBiasa = new Transaksi(3, produk1.getHarga());
        transaksiBiasa.tampilkanTransaksi();

        System.out.println("\n=== TRANSAKSI MEMBER/SISWA ===");
        TransaksiMember transaksiMember = new TransaksiMember(3, produk1.getHarga(), 10); // diskon 10%
        transaksiMember.tampilkanTransaksi();
    }
}