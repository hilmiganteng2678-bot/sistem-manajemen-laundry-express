package laundry.model;

public class CuciSatuan extends LayananLaundry {
    private int jumlahItem;
    private final double HARGA_PER_ITEM = 15000;

    public CuciSatuan(String idOrder, String namaPelanggan, boolean isExpress, int jumlahItem) {
        super(idOrder, namaPelanggan, isExpress);
        this.jumlahItem = jumlahItem;
    }

    @Override
    public double hitungBiaya() {
        double total = jumlahItem * HARGA_PER_ITEM;
        if (isExpress()) {
            total += 10000;
        }
        return total;
    }

    @Override
    public String getJenisLayanan() {
        return "Cuci Satuan (" + jumlahItem + " item)";
    }
}
