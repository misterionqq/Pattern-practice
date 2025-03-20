package ede.hse.sd.service;

import ede.hse.sd.bank.BankAccount;
import ede.hse.sd.category.Category;
import ede.hse.sd.category.CategoryType;
import ede.hse.sd.operation.Operation;
import ede.hse.sd.operation.OperationType;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;

import java.time.LocalDate;
import java.util.List;
import java.util.NoSuchElementException;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

class CategoryServiceTest {

    private CategoryService categoryService;

    @BeforeEach
    void setUp() {
        categoryService = new CategoryService();
    }

    @Test
    void createCategory() {
        Category category = categoryService.createCategory("1", CategoryType.EXPENSE, "Food");
        assertNotNull(category);
        assertEquals("1", category.getId());
        assertEquals(CategoryType.EXPENSE, category.getType());
        assertEquals("Food", category.getName());
    }

    @Test
    void getCategory() {
        categoryService.createCategory("1", CategoryType.EXPENSE, "Food");
        Category category = categoryService.getCategory("1");
        assertNotNull(category);
        assertEquals("1", category.getId());
    }

    @Test
    void getCategoryNotFound() {
        assertThrows(NoSuchElementException.class, () -> categoryService.getCategory("1"));
    }

    @Test
    void getAllCategories() {
        categoryService.createCategory("1", CategoryType.EXPENSE, "Food");
        categoryService.createCategory("2", CategoryType.INCOME, "Salary");
        List<Category> categories = categoryService.getAllCategories();
        assertEquals(2, categories.size());
    }

    @Test
    void updateCategory() {
        categoryService.createCategory("1", CategoryType.EXPENSE, "Food");
        Category updatedCategory = categoryService.updateCategory("1", "Groceries");
        assertEquals("Groceries", updatedCategory.getName());
    }

    @Test
    void updateCategoryNotFound() {
        assertThrows(NoSuchElementException.class, () -> categoryService.updateCategory("1", "Groceries"));
    }

    @Test
    void deleteCategory() {
        categoryService.createCategory("1", CategoryType.EXPENSE, "Food");
        categoryService.deleteCategory("1");
        assertThrows(NoSuchElementException.class, () -> categoryService.getCategory("1"));
    }

    @Test
    void deleteCategoryNotFound() {
        assertThrows(NoSuchElementException.class, () -> categoryService.deleteCategory("1"));
    }
}