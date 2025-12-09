package br.com.products.repository;

import br.com.products.model.Product;
import br.com.products.model.Tier;

import javax.swing.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Vector;

import static br.com.products.repository.TierCollectionRepository.save;

public class ProductColletionRepository {
    private static List<Product> products;

    static {
        products = new Vector<>();

        Product cellPhone = new Product();

        cellPhone.setName("Iphone 14 Pro Max")
                .setDescription("Apple Cell Phone")
                .setTier(TierCollectionRepository.findById(2L))
                .setRegistrationDate(LocalDateTime.now())
                .setPrice(BigDecimal.valueOf(12000));

        save(cellPhone);
    }

    public static List<Product> findAll() {
        return products;
    }

    public static Product save(Product product) {
        if (!products.contains(product)) {
            product.setId((long) products.size()+1);
            products.add(product);
            return product;
            } else {
            JOptionPane.showMessageDialog(null, "A product already exists under that name.");
            return null;
        }
        }

    public static List<Product> findByTier(Tier tier) {
        return products.stream().filter(p->p.getTier().equals(tier)).toList();
    }
}
