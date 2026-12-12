package laundry.model;

public abstract class LayananLaundry implements Transaksi {
    private String idOrder;
    private String namaPelanggan;
    private boolean isExpress;
    private String status;

    public LayananLaundry() {
        this.status = "Diproses";
    }

    public LayananLaundry(String idOrder, String namaPelanggan, boolean isExpress) {
        this.idOrder = idOrder;
        this.namaPelanggan = namaPelanggan;
        this.isExpress = isExpress;
        this.status = "Diproses";
    }

    public String getIdOrder() {
        return idOrder;
    }

    public String getNamaPelanggan() {
        return namaPelanggan;
    }

    public boolean isExpress() {
        return isExpress;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public abstract String getJenisLayanan();

    @Override
    public String cetakNota() {
        String tipe = isExpress ? "Express (+Rp 10.000)" : "Reguler";
        return "=== NOTA LAUNDRY EXPRESS ===\n"
             + "ID Order   : " + idOrder + "\n"
             + "Pelanggan  : " + namaPelanggan + "\n"
             + "Layanan    : " + getJenisLayanan() + "\n"
             + "Kecepatan  : " + tipe + "\n"
             + "Status     : " + status + "\n"
             + "Total Biaya: Rp " + String.format("%,.0f", hitungBiaya());
    }
}
