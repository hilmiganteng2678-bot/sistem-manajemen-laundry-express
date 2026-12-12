package laundry.service;

import laundry.model.LayananLaundry;
import java.util.ArrayList;

public class LaundryService {
    private static ArrayList<LayananLaundry> daftarOrder = new ArrayList<>();

    public void tambahOrder(LayananLaundry order) {
        daftarOrder.add(order);
    }

    public void ubahStatusSelesai(int index) {
        if (index >= 0 && index < daftarOrder.size()) {
            daftarOrder.get(index).setStatus("Selesai");
        }
    }

    public void hapusOrder(int index) {
        if (index >= 0 && index < daftarOrder.size()) {
            daftarOrder.remove(index);
        }
    }

    public ArrayList<LayananLaundry> getSemuaOrder() {
        return daftarOrder;
    }

    public double hitungTotalPendapatan() {
        double total = 0;
        for (LayananLaundry order : daftarOrder) {
            total += order.hitungBiaya();
        }
        return total;
    }
}
