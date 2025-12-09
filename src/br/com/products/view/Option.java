package br.com.products.view;

public enum Option {
    REGISTER_TIER(1, "Register Tier"),
    REGISTER_PRODUCT(2, "Register Product"),
    CHANGE_PRODUCT(3, "Change Product"),
    CONSULT_PRODUCT_BY_ID(4, "Consult Product by ID"),
    CONSULT_PRODUCT_BY_TIER(5, "Consult Product by Tier"),
    CLOSE_SYSTEM(6, "Close System");

    int id;
    String name;

    Option(int id, String name) {
        this.id = id;
        this.name = name;
    }

    public int getId() {
        return id;
    }

    public Option setId(int id) {
        this.id = id;
        return this;
    }

    public String getName() {
        return name;
    }

    public Option setName(String name) {
        this.name = name;
        return this;
    }

    @Override
    public String toString() {
        return name.toUpperCase();
    }
}
