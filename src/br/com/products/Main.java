package br.com.products;

import br.com.products.model.Product;
import br.com.products.model.Tier;
import br.com.products.repository.ProductColletionRepository;
import br.com.products.repository.TierCollectionRepository;
import br.com.products.view.Option;
import br.com.products.view.OptionView;
import br.com.products.view.ProductView;
import br.com.products.view.TierView;

import javax.swing.*;
import java.util.List;

public class Main {
    public static void main(String[] args) {

        Option option = null;

        do {
            option = OptionView.select();
            switch (option) {
                case REGISTER_TIER -> registerTier();
                case REGISTER_PRODUCT -> registerProduct();
                case CHANGE_PRODUCT -> changeProduct();
                case CONSULT_PRODUCT_BY_ID -> consultProductById();
                case CONSULT_PRODUCT_BY_TIER -> consultProductByTier();
                case CLOSE_SYSTEM -> closeSystem();
            }

        } while (option != Option.CLOSE_SYSTEM);

    }

    private static void changeProduct() {
        Product product = ProductView.select(null);
        ProductView.update(product);
    }

    private static void closeSystem() {
        System.exit(0);
    }

    private static void consultProductByTier() {
        Tier tier = TierView.select(null);
        List<Product> products = ProductColletionRepository.findByTier(tier);

        if (products.isEmpty()) {
            JOptionPane.showMessageDialog(null, "We did not find any products in the tier: " + tier.getName());
        } else {
            products.forEach(ProductView::show);
            products.forEach(System.out::println);
        }
    }

    private static void consultProductById() {

    }

    private static void registerProduct() {
        Product product = ProductView.form(new Product());
        ProductColletionRepository.save(product);
        ProductView.success(product);
    }

    private static void registerTier() {
        TierView view = new TierView();
        Tier tier = view.form(new Tier());
        TierCollectionRepository.save(tier);
        view.success(tier);
    }
}
