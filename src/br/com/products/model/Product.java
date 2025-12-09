package br.com.products.model;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Objects;

public class Product {
    private Long id;
    private String name;
    private String description;
    private BigDecimal price;
    private LocalDateTime registrationDate;
    private Tier tier;

    public Product() {
    }

    public Product(Long id, String name, String description, BigDecimal price, LocalDateTime registrationDate, Tier tier) {
        this.setId(id);
        this.setName(name);
        this.setDescription(description);
        this.setPrice(price);
        this.setRegistrationDate(registrationDate);
        this.setTier(tier);
    }

    public Product(String name, String description, BigDecimal price, LocalDateTime registrationDate, Tier tier) {
        this.setName(name);
        this.setDescription(description);
        this.setPrice(price);
        this.setRegistrationDate(registrationDate);
        this.setTier(tier);
    }


    public Long getId() {
        return id;
    }

    public Product setId(Long id) {
        this.id = id;
        return this;
    }

    public String getName() {
        return name;
    }

    public Product setName(String name) {
        this.name = name;
        return this;
    }

    public String getDescription() {
        return description;
    }

    public Product setDescription(String description) {
        this.description = description;
        return this;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public Product setPrice(BigDecimal price) {
        this.price = price;
        return this;
    }

    public LocalDateTime getRegistrationDate() {
        return registrationDate;
    }

    public Product setRegistrationDate(LocalDateTime registrationDate) {
        this.registrationDate = registrationDate;
        return this;
    }

    public Tier getTier() {
        return tier;
    }

    public Product setTier(Tier tier) {
        this.tier = tier;
        return this;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Product product = (Product) o;
        return Objects.equals(name, product.name);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(name);
    }

    @Override
    public String toString() {
        return name.toUpperCase();
    }
}
