package com.Ecommerce.Repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.Ecommerce.model.Category;

public interface CategoryRepository extends JpaRepository<Category , Long> {
	
	
	

}
