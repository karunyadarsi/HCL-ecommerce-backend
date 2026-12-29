package com.hcl.spring_demo.service;
import com.hcl.spring_demo.dto.FakeStoreProduct;
import com.hcl.spring_demo.exception.FakeStoreServiceException;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestClientException;
import java.util.*;
@Service
public class FakeStoreService {
 private final RestClient client;
 public FakeStoreService(RestClient fakeStoreRestClient){this.client=fakeStoreRestClient;}
 public List<FakeStoreProduct> fetchAll(){try{FakeStoreProduct[] data=client.get().uri("/products").retrieve().body(FakeStoreProduct[].class);return data==null?List.of():Arrays.asList(data);}catch(RestClientException ex){throw new FakeStoreServiceException("Could not retrieve products from FakeStore",ex);}}
 public FakeStoreProduct fetchById(Integer id){try{FakeStoreProduct data=client.get().uri("/products/{id}",id).retrieve().body(FakeStoreProduct.class);if(data==null)throw new FakeStoreServiceException("FakeStore returned an empty response",null);return data;}catch(RestClientException ex){throw new FakeStoreServiceException("Could not retrieve FakeStore product "+id,ex);}}
}