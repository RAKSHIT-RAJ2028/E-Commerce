package com.Ecommerce.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity (name= "categories")
public class Category {
	
        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
	    private Long categoryId;
        
        @NotNull
	    private String categoryName;

	    public Category() {}

	    // parameterized constructor
	    public Category(Long categoryId, String categoryName) {
	        this.categoryId = categoryId;
	        this.categoryName = categoryName;
	    }

	    
	    // Getter Setter
	    public String getCategoryName() {
	        return categoryName;
	    }

	    public void setCategoryName(String categoryName) {
	        this.categoryName = categoryName;
	    }

	    public Long getCategoryId() {
	        return categoryId;
	    }

	    public void setCategoryId(Long categoryId) {
	        this.categoryId = categoryId;
	    }
	}


