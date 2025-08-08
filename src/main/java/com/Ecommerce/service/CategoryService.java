package com.Ecommerce.service;

import java.util.List;

import com.Ecommerce.model.Category;

public interface CategoryService {
	
	
	 // Method 1 - Get All Category  (List Form)
	 List<Category> getAllCategories();
	 
	// Method 2 - Create Category
	 void createCategory(Category category);

	// Method 3 - Delete Category
	 String deleteCategory(Long categoryId);
	 
	// Method 4 - Update Category
	 Category updateCategory(Category category, Long categoryId);

}
