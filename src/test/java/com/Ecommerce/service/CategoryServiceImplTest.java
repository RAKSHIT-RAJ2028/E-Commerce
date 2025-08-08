package com.Ecommerce.service;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
//import static org.mockito.Mockito.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
//import org.springframework.web.server.ResponseStatusException;
//import org.springframework.web.server.ResponseStatusException;


import com.Ecommerce.model.Category;

public class CategoryServiceImplTest {
	
	private CategoryServiceImpl categoryService;

    @BeforeEach
    void setUp() {
        categoryService = new CategoryServiceImpl();
    }

    // Test case for getting all categories
    @Test
    void testGetAllCategories() {
        assertTrue(categoryService.getAllCategories().isEmpty());
        
        Category category = new Category();
        category.setCategoryName("Electronics");
        categoryService.createCategory(category);
        
        List<Category> categories = categoryService.getAllCategories();
        assertEquals(1, categories.size());
        assertEquals("Electronics", categories.get(0).getCategoryName());
    }

    // Test case for creating a category
    @Test
    void testCreateCategory() {
        Category category = new Category();
        category.setCategoryName("Books");

        categoryService.createCategory(category);
        List<Category> categories = categoryService.getAllCategories();

        assertEquals(1, categories.size());
        assertEquals("Books", categories.get(0).getCategoryName());
    }

    // Test case for deleting a category (successful scenario)
    @Test
    void testDeleteCategorySuccess() {
        Category category = new Category();
        category.setCategoryName("Furniture");
        categoryService.createCategory(category);

        Long categoryId = category.getCategoryId();
        String result = categoryService.deleteCategory(categoryId);

        assertTrue(result.contains("deleted successfully"));
        assertTrue(categoryService.getAllCategories().isEmpty());
    }

    // Test case for deleting a non-existing category
//    @Test
//    void testDeleteCategoryNotFound() {
//        Exception exception = assertThrows(ResponseStatusException.class, () -> {
//            categoryService.deleteCategory(999L);
//        });
//
//        assertTrue(exception.getMessage().contains("Resource not found"));
//    }

    // Test case for updating an existing category
    @Test
    void testUpdateCategorySuccess() {
        Category category = new Category();
        category.setCategoryName("Clothing");
        categoryService.createCategory(category);

        Category updatedCategory = new Category();
        updatedCategory.setCategoryName("Men's Clothing");

        Category result = categoryService.updateCategory(updatedCategory, category.getCategoryId());
        
        assertEquals("Men's Clothing", result.getCategoryName());
    }

    // Test case for updating a non-existing category
//    @Test
//    void testUpdateCategoryNotFound() {
//        Category updatedCategory = new Category();
//        updatedCategory.setCategoryName("Shoes");
//
//        Exception exception = assertThrows(ResponseStatusException.class, () -> {
//            categoryService.updateCategory(updatedCategory, 999L);
//        });
//
//        assertTrue(exception.getMessage().contains("Category not found"));
//    }

}
