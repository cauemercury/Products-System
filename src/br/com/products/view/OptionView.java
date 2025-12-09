package br.com.products.view;

import javax.swing.*;

public class OptionView {

    public static Option select() {

        Option ret = (Option) JOptionPane.showInputDialog(
                null,
                "Select an option",
                "Menu",
                JOptionPane.QUESTION_MESSAGE,
                null,
                Option.values(),
                Option.REGISTER_PRODUCT);

        return ret != null ? ret : Option.CLOSE_SYSTEM;
    }
}
