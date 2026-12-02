package com.example.module7.service;

import com.example.module7.dao.SaleDao;
import com.example.module7.dao.impl.SaleDaoImpl;
import com.example.module7.model.Sale;
import javafx.collections.ObservableList;

public class SaleService {
    private final SaleDao dao = new SaleDaoImpl();
    public ObservableList<Sale> findAllSales() { return dao.findAllSales(); }
    public void addSale(Sale sale) { validate(sale); dao.addSale(sale); }
    public void updateSale(Sale sale) { validate(sale); dao.updateSale(sale); }
    public void deleteSale(int id) { if (id <= 0) throw new IllegalArgumentException("ID transaksi tidak valid."); dao.deleteSale(id); }
    private void validate(Sale s) {
        if (s == null || s.getSaleDate() == null || s.getBookTitle() == null || s.getBookTitle().isBlank() || s.getCustomerEmail() == null || s.getCustomerEmail().isBlank()) throw new IllegalArgumentException("Tanggal, buku, dan pelanggan wajib diisi.");
        if (s.getQuantity() <= 0 || !Double.isFinite(s.getTotalPrice()) || s.getTotalPrice() < 0) throw new IllegalArgumentException("Jumlah harus lebih dari nol dan total tidak boleh negatif.");
    }
}
