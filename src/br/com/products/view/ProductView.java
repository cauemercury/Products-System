package br.com.products.view;

import br.com.products.model.Product;
import br.com.products.model.Tier;
import br.com.products.repository.ProductColletionRepository;

import javax.swing.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

public class ProductView {

    public static Product form(Product product) {

        Tier tier = null;

        do {
            tier = TierView.select(product.getTier());
        } while (tier==null);

        String name = "";
        do {
            name = JOptionPane.showInputDialog(null, "Provide the product name", product.getName());
        } while (name.equals(""));


        String description = "";
        do {
            description = JOptionPane.showInputDialog(null, "Provide a description of the product", product.getDescription());
        } while (description.equals(""));


        double price = 0;
        do {
            try{
                price = Double.parseDouble(JOptionPane.showInputDialog(null, "Provide the product price", product.getPrice()));
            }catch (Exception e) {
                price = 0;
            }
        } while (price <= 0);


        Product ret = product;
        ret.setTier(tier)
                .setName(name)
                .setDescription(description)
                .setRegistrationDate(LocalDateTime.now())
                .setPrice(BigDecimal.valueOf(price));
        return ret;
    }

    public void success() {
        JOptionPane.showMessageDialog(null, "The product was successfully saved!");
    }

    public static void success(Product product) {
        JOptionPane.showMessageDialog(null, "The product " + product.getName() + " was successfully saved!");
    }

    public static Product select(Product product) {
        Product ret = (Product) JOptionPane.showInputDialog(
                null,
                "Select an product",
                "Menu",
                JOptionPane.QUESTION_MESSAGE,
                null,
                ProductColletionRepository.findAll().toArray(),
                product == null ? 1 : product);
        return ret;
    }

    public static void update(Product product) {
        form(product);
        success(product);
        show(product);
    }

    public static void show(Product p) {
        System.out.println(p);
        String formattedText = String.format("PRODUCT: " + p.getName() + System.lineSeparator() + "DESCRIPTION: " + p.getDescription() + System.lineSeparator() + "TIER: " + p.getTier().toString() + System.lineSeparator() + "PRICE: %,.2f", p.getPrice());
        JOptionPane.showMessageDialog(null, formattedText);
    }


}
