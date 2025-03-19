// src/main/java/ede/hse/sd/service/CategoryService.java
package ede.hse.sd.service;

import ede.hse.sd.category.Category;
import ede.hse.sd.category.CategoryType;
import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;

public class CategoryService {
    private final List<Category> categories;

    public CategoryService() {
        this.categories = new ArrayList<>();
    }

    public Category createCategory(String id, CategoryType type, String name) {
        Category category = new Category(id, type, name);
        categories.add(category);
        return category;
    }

    public Category getCategory(String id) {
        return categories.stream()
                .filter(category -> category.getId().equals(id))
                .findFirst()
                .orElseThrow(() -> new NoSuchElementException("Category not found with id: " + id));
    }

    public List<Category> getAllCategories(){
        return new ArrayList<>(categories);
    }

    public Category updateCategory(String id, String newName) {
        Category category = getCategory(id);
        if (newName!=null && !newName.isBlank()){
            category.setName(newName);
        }
        return category;
    }

    public void deleteCategory(String id) {
        Category category = getCategory(id); // Reuse getCategory for consistency
        categories.remove(category);
    }
}