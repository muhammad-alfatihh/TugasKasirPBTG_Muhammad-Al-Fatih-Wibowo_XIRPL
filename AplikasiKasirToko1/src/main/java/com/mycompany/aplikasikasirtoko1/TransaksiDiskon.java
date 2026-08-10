package com.mycompany.aplikasikasirtoko1;

// Kelas induk (superclass)
class Transaksi {
    protected int jumlahBeli;
    protected double totalHargaAwal;

    public Transaksi(int jumlahBeli, double hargaSatuan) {
        this.jumlahBeli = jumlahBeli;
        this.totalHargaAwal = jumlahBeli * hargaSatuan;
    }

    public double hitungTotal() {
        return totalHargaAwal;
    }

    public void tampilkanTransaksi() {
        System.out.println("Jumlah Beli   : " + jumlahBeli);
        System.out.println("Total Harga   : Rp" + totalHargaAwal);
    }
}

// Kelas anak (subclass) — mewarisi Transaksi
class TransaksiMember extends Transaksi {
    private double diskonPersen;

    public TransaksiMember(int jumlahBeli, double hargaSatuan, double diskonPersen) {
        super(jumlahBeli, hargaSatuan); // memanggil constructor superclass
        this.diskonPersen = diskonPersen;
    }

    @Override
    public double hitungTotal() {
        double diskon = totalHargaAwal * (diskonPersen / 100);
        return totalHargaAwal - diskon;
    }

    @Override
    public void tampilkanTransaksi() {
        super.tampilkanTransaksi();
        System.out.println("Status        : Member/Siswa");
        System.out.println("Diskon        : " + diskonPersen + "%");
        System.out.println("Total Bayar   : Rp" + hitungTotal());
    }
}