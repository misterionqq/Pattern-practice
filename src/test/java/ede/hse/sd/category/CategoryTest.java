package ede.hse.sd.category;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class CategoryTest {

    @Test
    void constructor_ValidArguments_CreatesObject() {
        Category category = new Category("456", CategoryType.EXPENSE, "Food");
        assertEquals("456", category.getId());
        assertEquals(CategoryType.EXPENSE, category.getType());
        assertEquals("Food", category.getName());
    }

    @Test
    void setName_ValidName_SetsName() {
        Category category = new Category("456", CategoryType.EXPENSE, "Food");
        category.setName("Groceries");
        assertEquals("Groceries", category.getName());
    }
    @Test
    void testToString() {
        Category category = new Category("456", CategoryType.EXPENSE, "Food");
        String expected = "Category{id='456', type=EXPENSE, name='Food'}";
        assertEquals(expected, category.toString());
    }
}