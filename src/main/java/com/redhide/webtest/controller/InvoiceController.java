package com.redhide.webtest.controller;

import com.redhide.webtest.models.Invoice;
import com.redhide.webtest.service.InvoiceService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("api/invoice")
public class InvoiceController {
    private final InvoiceService invoiceService;

    public InvoiceController(InvoiceService invoiceService) {
        this.invoiceService = invoiceService;
    }

    @GetMapping("{id}")
    public ResponseEntity<Invoice> get(@PathVariable String id) {
        return ResponseEntity.ok(invoiceService.findById(Long.parseLong(id)));
    }

    @PostMapping("")
    public ResponseEntity<Invoice> create(@RequestParam String label, @RequestParam Double amount, @RequestParam Long user_id, @RequestParam Long category_id) {
        Invoice newInvoice = invoiceService.add(label,amount,user_id,category_id);
        return ResponseEntity.ok(newInvoice);
    }

    @DeleteMapping("{id}/delete")
    public ResponseEntity<Boolean> delete(@PathVariable String id) {
        invoiceService.delete(Long.parseLong(id));
        return ResponseEntity.ok(true);
    }
}
