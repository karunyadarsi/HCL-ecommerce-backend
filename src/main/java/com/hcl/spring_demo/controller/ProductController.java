package com.hcl.spring_demo.controller;
import com.hcl.spring_demo.dto.*;
import com.hcl.spring_demo.model.Product;
import com.hcl.spring_demo.service.ProductService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import org.springframework.data.domain.Page;
import org.springframework.http.*;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController @RequestMapping("/api/products") @Validated
public class ProductController {
 private final ProductService service;
 public ProductController(ProductService service){this.service=service;}
 @PostMapping public ResponseEntity<Product> create(@Valid @RequestBody Product product){return ResponseEntity.status(HttpStatus.CREATED).body(service.create(product));}
 @GetMapping public Page<Product> getAll(@RequestParam(defaultValue="0") @Min(0) int page,@RequestParam(defaultValue="10") @Min(1) @Max(100) int size){return service.getAll(page,size);}
 @GetMapping("/{id}") public Product getById(@PathVariable @Min(1) Integer id){return service.getById(id);}
 @PutMapping("/{id}") public Product update(@PathVariable @Min(1) Integer id,@Valid @RequestBody Product product){return service.update(id,product);}
 @DeleteMapping("/{id}") public ResponseEntity<ApiMessage> delete(@PathVariable @Min(1) Integer id){service.delete(id);return ResponseEntity.ok(new ApiMessage("Product deleted successfully"));}
 @GetMapping("/search") public List<Product> search(@RequestParam @NotBlank String name){return service.search(name);}
 @GetMapping("/fakestore") public List<FakeStoreProduct> fakeStoreAll(){return service.fakeStoreAll();}
 @GetMapping("/fakestore/{id}") public FakeStoreProduct fakeStoreById(@PathVariable @Min(1) Integer id){return service.fakeStoreById(id);}
 @PostMapping("/fakestore/{id}/import") public ResponseEntity<Product> importFakeStore(@PathVariable @Min(1) Integer id){return ResponseEntity.status(HttpStatus.CREATED).body(service.importFakeStore(id));}
}