package com.streamapi.models;

import java.util.List;

public class Category {
    public String name;
    public List<Category> subCategories;

    public Category(String name, List<Category> subCategories) {
        this.name = name;
        this.subCategories = subCategories;
    }
}
