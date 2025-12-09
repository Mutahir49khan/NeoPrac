package com.nt.controller;

import java.net.URI;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.nt.entity.Customer;
import com.nt.feignclient.ProductClient;
import com.nt.repository.CustomerRepository;

@RestController
@RequestMapping("customers")
public class CustomerController {
	

       @Autowired
	    private  CustomerRepository repo;
        @Autowired
	    private  ProductClient productClient;

	  
	    @PostMapping
	    public ResponseEntity<Customer> create(@Validated @RequestBody Customer c) {
	        Customer saved = repo.save(c);
	        return ResponseEntity.created(URI.create("customers/" + saved.getId())).body(saved);
	    }

	    @GetMapping
	    public List<Customer> all() {
	        return repo.findAll();
	    }

	    @GetMapping("getbyid/{id}")
	    public ResponseEntity<?> get(@PathVariable Long id) {
	        Optional<Customer> opt = repo.findById(id);
	        if (opt.isEmpty()) {
	            return ResponseEntity.notFound().build();
	        }

	        Customer customer = opt.get();

	        if (customer.getFavPrdctid()==0) {
	            return ResponseEntity.ok(customer);
	        }

	        ResponseEntity<Map<String, Object>> resp = productClient.getProduct(customer.getFavPrdctid());
	        Map<String, Object> productMap = resp != null ? resp.getBody() : null;

	        if (productMap == null) {
	            productMap = new HashMap<>();
	            productMap.put("id", -1);
	            productMap.put("name", "unknown-product");
	            productMap.put("description", "product information unavailable");
	            productMap.put("price", 0.0);
	            productMap.put("unavailable", true);
	        }

	        Map<String, Object> combined = new HashMap<>();
	        combined.put("customer", customer);
	        combined.put("favouriteProduct", productMap);
	        return ResponseEntity.ok(combined);
	    }

	    @PutMapping("replace/{id}")
	    public ResponseEntity<Customer> update(@PathVariable Long id, @Validated @RequestBody Customer incoming) {
	        return repo.findById(id)
	                .map(existing -> {
	                    existing.setName(incoming.getName());
	                    existing.setEmail(incoming.getEmail());
	                    existing.setFavPrdctid(incoming.getFavPrdctid());
	                    Customer saved = repo.save(existing);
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


