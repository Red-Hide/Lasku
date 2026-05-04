package com.redhide.webtest.Repository;

import com.redhide.webtest.Models.Invoice;
import org.springframework.data.repository.CrudRepository;

public interface InvoiceRepository extends CrudRepository<Invoice, Long> {
}
