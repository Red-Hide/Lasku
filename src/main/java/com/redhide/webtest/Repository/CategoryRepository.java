package com.redhide.webtest.Repository;

import com.redhide.webtest.Models.Categories;
import org.springframework.data.repository.CrudRepository;

public interface CategoryRepository extends CrudRepository<Categories, Long> {
}
