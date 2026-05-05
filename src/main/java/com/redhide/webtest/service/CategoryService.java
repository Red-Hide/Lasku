package com.redhide.webtest.service;

import com.redhide.webtest.exceptions.ResourceNotFoundException;
import com.redhide.webtest.models.Category;
import com.redhide.webtest.repository.CategoryRepository;
import jakarta.annotation.Nullable;
import org.springframework.stereotype.Service;

@Service
public class CategoryService {
    private final CategoryRepository categoryRepository;

    public CategoryService(CategoryRepository categoryRepository) {
        this.categoryRepository = categoryRepository;
    }

    public Category add(String name){
        final Category newCategory = new Category(name);
        categoryRepository.save(newCategory);
        return newCategory;
    }

    public void delete(Long id){
        if(categoryRepository.existsById(id)) {
            categoryRepository.deleteById(id);
        }else{
            throw new ResourceNotFoundException("Category not found with id: " + id);
        }
    }

    @Nullable
    public Category findById(Long id){
        return categoryRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Category not found with id " + id));
    }

    public Category getReferenceById(Long id){
        return categoryRepository.getReferenceById(id);
    }
}
