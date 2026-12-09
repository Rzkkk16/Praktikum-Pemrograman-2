package com.example.module7.service;

import com.example.module7.dao.SaleDao;
import com.example.module7.dao.impl.SaleDaoImpl;
import com.example.module7.model.Sale;
import javafx.collections.ObservableList;

public class SaleService {
    private final SaleDao saleDao = new SaleDaoImpl();

    public void addSale(Sale sale) {
        validateSale(sale);
        saleDao.addSale(sale);
    }

    public ObservableList<Sale> findAllSales() {
        return saleDao.findAllSales();
    }

    public void updateSale(Sale sale) {
        validateSale(sale);
        saleDao.updateSale(sale);
    }

    public void deleteSale(int saleId) {
        saleDao.deleteSale(saleId);
    }

    private void validateSale(Sale sale) {
        if (sale.getBookTitle() == null || sale.getBookTitle().isEmpty() ||
                sale.getCustomerEmail() == null || sale.getCustomerEmail().isEmpty() ||
                sale.getSaleDate() == null) {
            throw new IllegalArgumentException("All sale fields must be filled.");
        }
    }
}
