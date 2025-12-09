package br.com.products.model;

import java.util.Objects;

public class Tier {
    private Long id;
    private String name;

    public Tier() {
    }

    public Tier(Long id, String name) {
        this.setId(id);
        this.setName(name);
    }

    public Tier(String name) {
        this.setName(name);
    }

    public String getName() {
        return name;
    }

    public Tier setName(String name) {
        this.name = name;
        return this;
    }

    public Long getId() {
        return id;
    }

    public Tier setId(Long id) {
        this.id = id;
        return this;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Tier tier = (Tier) o;
        return Objects.equals(name, tier.name);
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
