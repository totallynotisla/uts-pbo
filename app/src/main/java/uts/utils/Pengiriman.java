package uts.utils;

public class Pengiriman {
    final int BIAYA_PER_2KM = 5000;
    private int biaya;

    public int hitungBiaya(int jarak) {
        biaya = (jarak / 2) * BIAYA_PER_2KM;
        return biaya;
    }

    public int getBiaya() {
        return biaya;
    }
}
