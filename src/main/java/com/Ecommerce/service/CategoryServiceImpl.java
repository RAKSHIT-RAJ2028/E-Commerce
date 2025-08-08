package com.Ecommerce.service;

//import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.Ecommerce.Repositories.CategoryRepository;
import com.Ecommerce.model.Category;

@Service
public class CategoryServiceImpl implements CategoryService {

//	 private List<Category> categories = new ArrayList<>();
//	 private Long nextId = 1L;

	@Autowired
	private CategoryRepository categoryRepository;

	// Method 1 - Get All Category (List Form)
	@Override
	public List<Category> getAllCategories() {
		return categoryRepository.findAll();
	}

	// Method 2 - Create Category
	@Override
	public void createCategory(Category category) {
//	        category.setCategoryId(nextId++);
		categoryRepository.save(category);
	}

	// Method 3 - Delete Category
	@Override
	public String deleteCategory(Long categoryId) {
		Category category = categoryRepository.findById(categoryId)
				.orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Resource Not Found"));
		
		categoryRepository.delete(category);
		return "Category with categoryId: " + categoryId + " deleted successfully !!";
	}

	// Method 4 - Update Category
	@Override
	public Category updateCategory(Category category, Long categoryId) {
//	    	Optional<Category> savedCategoryOptional = categoryRepository.findById(categoryId);

		Category savedCategory = categoryRepository.findById(categoryId)
				.orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Resource Not Found"));

		category.setCategoryId(categoryId);
		savedCategory = categoryRepository.save(category);
		return savedCategory;

	}
}
