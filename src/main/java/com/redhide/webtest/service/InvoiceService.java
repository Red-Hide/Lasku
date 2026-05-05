package com.redhide.webtest.service;

import com.redhide.webtest.exceptions.ResourceNotFoundException;
import com.redhide.webtest.models.Category;
import com.redhide.webtest.models.Invoice;
import com.redhide.webtest.repository.CategoryRepository;
import com.redhide.webtest.repository.InvoiceRepository;
import jakarta.annotation.Nullable;
import org.springframework.stereotype.Service;

@Service
public class InvoiceService {
    private final InvoiceRepository invoiceRepository;
    private final CategoryService categoryService;
    private final UserService userService;
    private final CategoryRepository categoryRepository;

    public InvoiceService(InvoiceRepository invoiceRepository, CategoryService categoryService, UserService userService, CategoryRepository categoryRepository) {
        this.invoiceRepository = invoiceRepository;
        this.categoryService = categoryService;
        this.userService = userService;
        this.categoryRepository = categoryRepository;
    }

    public Invoice add(String label, Double amount, Long user_id, Long category_id){
        Invoice invoice = new Invoice();
        invoice.label = label;
        invoice.amount = amount;
        
        invoice.category = categoryService.getReferenceById(category_id);
        invoice.user = userService.getReferenceById(user_id);
        return invoice;
    }

    @Nullable
    public Invoice findById(Long id){
        return invoiceRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Category not found with id " + id));
    }

    public void delete(Long id){
        if(categoryRepository.existsById(id)) {
            categoryRepository.deleteById(id);
        }else{
            throw new ResourceNotFoundException("Category not found with id " + id);
        }
    }
}
