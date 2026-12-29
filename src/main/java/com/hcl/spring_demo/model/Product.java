
package com.hcl.spring_demo.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;

import java.math.BigDecimal;

@Entity
@Table(name = "products")
public class Product {

 @Id
 @GeneratedValue(strategy = GenerationType.IDENTITY)
 private Integer id;

 @NotBlank(message = "Product name is required")
 @Size(max = 120, message = "Product name must not exceed 120 characters")
 @Column(nullable = false, length = 120)
 private String name;

 @NotNull(message = "Quantity is required")
 @Min(value = 0, message = "Quantity cannot be negative")
 @Column(nullable = false)
 private Integer qty;

 @NotNull(message = "Price is required")
 @DecimalMin(
         value = "0.0",
         inclusive = false,
         message = "Price must be greater than zero"
 )
 @Digits(
         integer = 10,
         fraction = 2,
         message = "Price can have at most two decimal places"
 )
 @Column(nullable = false, precision = 12, scale = 2)
 private BigDecimal price;

 @Column(length = 1000)
 private String description;

 private String category;

 @Column(length = 1000)
 private String image;

 public Product() {
 }

 public Product(Integer id, String name, Integer qty,
                BigDecimal price, String description,
                String category, String image) {
  this.id = id;
  this.name = name;
  this.qty = qty;
  this.price = price;
  this.description = description;
  this.category = category;
  this.image = image;
 }

 public Integer getId() {
  return id;
 }

 public void setId(Integer id) {
  this.id = id;
 }

 public String getName() {
  return name;
 }

 public void setName(String name) {
  this.name = name;
 }

 public Integer getQty() {
  return qty;
 }

 public void setQty(Integer qty) {
  this.qty = qty;
 }

 public BigDecimal getPrice() {
  return price;
 }

 public void setPrice(BigDecimal price) {
  this.price = price;
 }

 public String getDescription() {
  return description;
 }

 public void setDescription(String description) {
  this.description = description;
 }

 public String getCategory() {
  return category;
 }

 public void setCategory(String category) {
  this.category = category;
 }

 public String getImage() {
  return image;
 }

 public void setImage(String image) {
  this.image = image;
 }
}
