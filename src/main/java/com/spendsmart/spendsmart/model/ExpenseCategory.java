package com.spendsmart.spendsmart.model;

import jakarta.persistence.*;

@Entity
@Table(name = "ExpenseCategory")
public class ExpenseCategory {
        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private int id;
        private String excategory;

        public ExpenseCategory(String excategory) {
                this.excategory = excategory;
        }

        public ExpenseCategory() {

        }

        public int getId() {
                return id;
        }

        public void setId(int id) {
                this.id = id;
        }

        public String getExcategory() {
                return excategory;
        }

        public void setExcategory(String excategory) {
                this.excategory = excategory;
        }
}
