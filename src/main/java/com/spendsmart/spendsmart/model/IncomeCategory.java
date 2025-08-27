package com.spendsmart.spendsmart.model;

import jakarta.persistence.*;

@Entity
@Table(name = "IncomeCategory")
public class IncomeCategory {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private String incategory;

    public IncomeCategory(String incategory) {
        this.incategory = incategory;   // <-- assign here, otherwise null will be stored
    }

    public IncomeCategory() {

    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getIncategory() {
        return incategory;
    }

    public void setIncategory(String incategory) {
        this.incategory = incategory;
    }
}
