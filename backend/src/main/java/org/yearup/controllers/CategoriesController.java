package org.yearup.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.yearup.models.Category;
import org.yearup.models.Product;
import org.yearup.service.CategoryService;
import org.yearup.service.ProductService;

import java.util.List;

// add the annotations to make this a REST controller
// add the annotation to make this controller the endpoint for the following url
    // http://localhost:8080/categories
// add annotation to allow cross site origin requests
@RestController
@RequestMapping("categories")
@CrossOrigin

public class CategoriesController
{
    private CategoryService categoryService;
    private ProductService productService;


    // create an Autowired constructor to inject the categoryService and productService

    @Autowired
    public CategoriesController(CategoryService categoryService,ProductService productService){
        // Spring hands us the services it already created (dependency injection)
        this.categoryService = categoryService;
        this.productService = productService;
    }

    // GET /categories - anyone can see the full list of categories
    @GetMapping
    public List<Category> getAll()
    {
        // ask the service for every category and send them back as JSON
        return categoryService.getAllCategories();
    }

    // GET /categories/{id} - anyone can look up one category by its id
    @GetMapping("{id}")
    public ResponseEntity<Category> getById(@PathVariable int id)
    {
        // ask the service for the category with this id
        Category foundCategory = categoryService.getById(id);
        // nothing found with that id - send back 404 Not Found
        if (foundCategory == null)
        {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        // found it - send it back with 200 OK
        return  ResponseEntity.ok(foundCategory);
    }

    // GET /categories/{categoryId}/products - anyone can see every product in one category
    @GetMapping("{categoryId}/products")
    public List<Product> getProductsById(@PathVariable int categoryId)
    {
        // ask the product service for every product with this category id
        return productService.listByCategoryId(categoryId);
    }

    // POST /categories - only an admin can add a new category
    @PostMapping
    @PreAuthorize("hasRole ('ADMIN')")
    public ResponseEntity<Category> addCategory(@RequestBody Category newCategory)
    {
        // ask the service to save the new category
        Category savedCategory = categoryService.create(newCategory);

        // send it back with 201 created
        return ResponseEntity.status(HttpStatus.CREATED).body(savedCategory);
    }


    // PUT /categories/{id} - only admin can edit a category
    @PutMapping("{id}")
    @PreAuthorize ("hasRole('ADMIN')")
    public ResponseEntity<Category> updateCategory(@PathVariable int id, @RequestBody Category updatedCategory)
    {
        // ask the service to update the category with this id
        Category savedCategory = categoryService.update(id,updatedCategory);

        // the service sends back null when that id doesn't exist - 404 Not Found
        if (savedCategory == null)
        {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        // the update worked - send back 200 OK
        return ResponseEntity.ok(savedCategory);
    }


    // DELETE /categories/{id} - only admin can remove a category
    @DeleteMapping("{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> deleteCategory(@PathVariable int id)
    {
        // no category has that id - send back 404 Not Found
        if (categoryService.getById(id) == null)
        {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        // delete it, then send back 204 no content
        categoryService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
