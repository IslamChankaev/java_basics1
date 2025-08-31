package com.springexample.service;

import com.springexample.entity.Category;
import com.springexample.repository.CategoryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CategoryService {

    private final CategoryRepository categoryRepository;

    @Autowired
    public CategoryService(CategoryRepository categoryRepository) {
        this.categoryRepository = categoryRepository;
    }

    public List<Category> getAllCategories() {
        return categoryRepository.findAll();
    }

    public Category getCategoryById(Long id) {
        return categoryRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Категория с id " + id + " не найдена"));
    }

    public Category createCategory(Category category) {
        if (categoryRepository.existsByTitle(category.getTitle())) {
            throw new RuntimeException("Категория с названием '" + category.getTitle() + "' уже существует");
        }
        return categoryRepository.save(category);
    }

    public Category updateCategory(Category category) {
        Category existingCategory = getCategoryById(category.getId());

        if (!existingCategory.getTitle().equals(category.getTitle()) &&
                categoryRepository.existsByTitle(category.getTitle())) {
            throw new RuntimeException("Категория с названием '" + category.getTitle() + "' уже существует");
        }

        existingCategory.setTitle(category.getTitle());
        return categoryRepository.save(existingCategory);
    }

    public void deleteCategory(Long id) {
        Category category = getCategoryById(id);
        categoryRepository.delete(category);
    }
}