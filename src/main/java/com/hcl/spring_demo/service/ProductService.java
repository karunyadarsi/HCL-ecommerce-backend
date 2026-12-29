
package com.hcl.spring_demo.service;

import com.hcl.spring_demo.dto.FakeStoreProduct;
import com.hcl.spring_demo.exception.ProductNotFoundException;
import com.hcl.spring_demo.model.Product;
import com.hcl.spring_demo.repository.ProductRepository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;

@Service
@Transactional
public class ProductService {

 private final ProductRepository repository;
 private final FakeStoreService fakeStore;

 public ProductService(ProductRepository repository, FakeStoreService fakeStore) {
  this.repository = repository;
  this.fakeStore = fakeStore;
 }

 public Product create(Product product) {
  product.setId(null);
  return repository.save(product);
 }

 @Transactional(readOnly = true)
 public Page<Product> getAll(int page, int size) {
  if (page < 0 || size < 1 || size > 100) {
   throw new IllegalArgumentException(
           "Page must be non-negative and size must be between 1 and 100"
   );
  }

  return repository.findAll(
          PageRequest.of(page, size, Sort.by("id").ascending())
  );
 }

 @Transactional(readOnly = true)
 public Product getById(Integer id) {
  return repository.findById(id)
          .orElseThrow(() ->
                  new ProductNotFoundException(
                          "Product not found with id " + id
                  )
          );
 }

 public Product update(Integer id, Product changes) {
  Product current = getById(id);

  current.setName(changes.getName());
  current.setQty(changes.getQty());
  current.setPrice(changes.getPrice());
  current.setDescription(changes.getDescription());
  current.setCategory(changes.getCategory());
  current.setImage(changes.getImage());

  return repository.save(current);
 }

 public void delete(Integer id) {
  Product product = getById(id);
  repository.delete(product);
 }

 @Transactional(readOnly = true)
 public List<Product> search(String name) {
  return repository.findByNameContainingIgnoreCase(name);
 }

 @Transactional(readOnly = true)
 public List<FakeStoreProduct> fakeStoreAll() {
  return fakeStore.fetchAll();
 }

 @Transactional(readOnly = true)
 public FakeStoreProduct fakeStoreById(Integer id) {
  return fakeStore.fetchById(id);
 }

 public Product importFakeStore(Integer id) {
  FakeStoreProduct remote = fakeStore.fetchById(id);

  Product product = new Product();
  product.setName(remote.title());
  product.setQty(0);
  product.setPrice(BigDecimal.valueOf(remote.price()));
  product.setDescription(remote.description());
  product.setCategory(remote.category());
  product.setImage(remote.image());

  return repository.save(product);
 }
}
