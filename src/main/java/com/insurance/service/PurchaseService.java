package com.insurance.service;

import java.util.List;
import com.insurance.dao.PurchaseDAO;
import com.insurance.entity.Purchase;

public class PurchaseService {

    private PurchaseDAO purchaseDAO = new PurchaseDAO();

    public void purchasePolicy(Purchase purchase) {
        purchaseDAO.savePurchase(purchase);
    }

    // Admin: get all purchases
    public List<Purchase> getPurchases() {
        return purchaseDAO.getAllPurchases();
    }

    // Customer: get purchases for a specific customer
    public List<Purchase> getPurchasesByCustomer(Long customerId) {
        return purchaseDAO.getPurchasesByCustomer(customerId);
    }
}