package com.hcl.spring_demo.dto;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
@JsonIgnoreProperties(ignoreUnknown=true)
public record FakeStoreProduct(Integer id,String title,Double price,String description,String category,String image) {}