package br.com.products.view;

import br.com.products.model.Tier;
import br.com.products.repository.TierCollectionRepository;
import javax.swing.*;

public class TierView {

    static TierCollectionRepository repository;

    public static Tier select(Tier tier) {
        Tier ret = (Tier) JOptionPane.showInputDialog(
                null,
                "Select an Tier",
                "Menu",
                JOptionPane.QUESTION_MESSAGE,
                null,
                repository.findAll().toArray(),
                tier == null ? 1 : tier);
        return ret;
    }

    public void success() {
        JOptionPane.showMessageDialog(null, "The tier was successfully saved!");
    }

    public void success(Tier tier) {
        JOptionPane.showMessageDialog(null, "The tier " + tier.getName() + " was successfully saved!");
    }

    public static Tier form(Tier tier) {
        String name = JOptionPane.showInputDialog(null, "Please provide the tier name", tier != null ? tier.getName() : "");
        return new Tier(name);
    }

}
