package com.ecommerce;

import com.ecommerce.ui.CustomerCatalogFrame;

import javax.swing.SwingUtilities;

public class App {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            CustomerCatalogFrame customerCatalog = new CustomerCatalogFrame();
            customerCatalog.setVisible(true);
        });
    }
}
