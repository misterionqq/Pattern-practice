package ede.hse.sd.dto;

import ede.hse.sd.category.CategoryType;

public class CategoryDto {
    public String id;
    public CategoryType type;
    public String name;

    public CategoryDto() {}

    public CategoryDto(String id, CategoryType type, String name) {
        this.id = id;
        this.type = type;
        this.name = name;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public CategoryType getType() {
        return type;
    }

    public void setType(CategoryType type) {
        this.type = type;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}