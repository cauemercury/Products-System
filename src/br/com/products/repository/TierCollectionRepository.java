package br.com.products.repository;

import br.com.products.model.Product;
import br.com.products.model.Tier;

import javax.swing.*;
import java.security.PublicKey;
import java.util.List;
import java.util.Vector;

public class TierCollectionRepository {

    private static List<Tier> tiers;

    static {
        tiers = new Vector<>();

        Tier eletronics = new Tier(1L,"Eletronics");
        Tier cellPhones = new Tier(2L,"Cell Phones");
        Tier books = new Tier(3L,"Books");
        tiers.add(eletronics);
        tiers.add(cellPhones);
        tiers.add(books);

    }

    public static List<Tier> findAll() {
        return tiers;
    }

    public static Tier findById(Long id) {
        return tiers.stream()
                .filter(c->c.getId().equals(id))
                .findFirst()
                .orElse(null);
    }

    public static List<Tier> findByName(String name) {
        return tiers.stream()
                .filter(c->c.getName().equalsIgnoreCase(name))
                .toList();
    }

    public static Tier save(Tier tier) {
        if (!tiers.contains(tier)) {
            tier.setId((long)tiers.size() +1);
            tiers.add(tier);
            return tier;
        } else {
            JOptionPane.showMessageDialog(null, "A tier with the given name already exists.");
            return null;
        }
    }


}
