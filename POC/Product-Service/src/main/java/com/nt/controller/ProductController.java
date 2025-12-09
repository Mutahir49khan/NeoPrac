package com.nt.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.nt.entity.Product;
import com.nt.repository.ProductRepository;

@RestController
@RequestMapping("/products")
public class ProductController {
	
	@Autowired
	private ProductRepository repo;
	
	
	@GetMapping
	public List<Product> getAllProducts(){
	    return 	repo.findAll();
	}
	
	
	 @GetMapping("getbyid/{id}")
	    public ResponseEntity<Product> get(@PathVariable Long id) {
	        return repo.findById(id).map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
	    }

	    @PutMapping("replace/{id}")
	    public ResponseEntity<Product> update(@PathVariable Long id, @Validated @RequestBody Product incoming) {
	        return repo.findById(id)
	                .map(existing -> {
	                    existing.setName(incoming.getName());
	                    existing.setDescription(incoming.getDescription());
	                    existing.setPrice(incoming.getPrice());
	                    Product saved = repo.save(existing);
	                    return ResponseEntity.ok(saved);
	                }).orElseGet(() -> ResponseEntity.notFound().build());
	    }

	    @DeleteMapping("delete/{id}")
	    public ResponseEntity<Void> delete(@PathVariable Long id) {
	        if (repo.existsById(id)) {
	            repo.deleteById(id);
	            return ResponseEntity.noContent().build();
	        } else {
	            return ResponseEntity.notFound().build();
	        }
	    }
}
