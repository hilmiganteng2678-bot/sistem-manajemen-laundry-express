package laundry.model;

public class CuciKiloan extends LayananLaundry {
    private double beratKg;
    private final double HARGA_PER_KG = 7000;

    public CuciKiloan(String idOrder, String namaPelanggan, boolean isExpress, double beratKg) {
        super(idOrder, namaPelanggan, isExpress);
        this.beratKg = beratKg;
    }

    @Override
    public double hitungBiaya() {
        double total = beratKg * HARGA_PER_KG;
        if (isExpress()) {
            total += 10000;
        }
        return total;
    }

    @Override
    public String getJenisLayanan() {
        return "Cuci Kiloan (" + beratKg + " kg)";
    }
}
