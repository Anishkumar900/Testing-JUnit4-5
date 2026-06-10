package com.testing.serviceImpl;

import com.testing.entity.Product;
import com.testing.repojectory.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ProductServiceImpl {

  private final ProductRepository productRepository;

  public Product createProduct(Product product){
      return productRepository.save(product);
  }

  public Product getProduct(Long id){
      return productRepository.findById(id).orElseThrow(()->new RuntimeException("Id not found"));
  }

  private Product productUpdate(Product product){
      Product existProduct = productRepository.findById(product.getId()).orElseThrow(()-> new RuntimeException("Product id not found!"));
      existProduct.setProductName(product.getProductName());
      existProduct.setPrice(product.getPrice());
      existProduct.setDescription(product.getDescription());

      return productRepository.save(existProduct);
  }
}
