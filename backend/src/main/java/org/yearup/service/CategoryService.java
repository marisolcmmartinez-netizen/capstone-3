package org.yearup.service;

import org.springframework.stereotype.Service;
import org.yearup.models.Category;
import org.yearup.repository.CategoryRepository;

import java.util.List;

@Service
public class CategoryService
{
    private final CategoryRepository categoryRepository;

    public CategoryService(CategoryRepository categoryRepository)
    {
        this.categoryRepository = categoryRepository;
    }

    public List<Category> getAllCategories()
    {
        // ask the repository for every row in the categories table
        return categoryRepository.findAll();
    }

    public Category getById(int categoryId)
    {
        // look up one category by its id  - if it doesn't exist send back null
        return categoryRepository.findById(categoryId).orElse(null);
    }

    public Category create(Category newCategory)
    {
        // set the id to 0 so the database picks the next id so we never overwrite an existing category
        newCategory.setCategoryId(0);

        // save the new category and send it back with its new id
        return categoryRepository.save(newCategory);
    }

    public Category update(int categoryId, Category category)
    {
        // update category and return the updated category
        return null;
    }

    public void delete(int categoryId)
    {
        // delete category
    }
}
