package com.testing.serviceImpl;

import com.testing.entity.Product;
import com.testing.repojectory.ProductRepository;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class ProductServiceImplTest {

    @Mock
    private ProductRepository productRepository;

    @InjectMocks
    private ProductServiceImpl productService;



    @BeforeEach
    public void beforeEach(){

    }

    @Test
    @DisplayName("create product!")
    void createProductTest(){
        Product product=new Product();
        product.setId(1L);
        product.setProductName("Laptop");
        product.setDescription("Dell Laptop");
        product.setPrice(50000.0f);
        when(productRepository.save(product)).thenReturn(product);

        Product saveProduct = productService.createProduct(product);
        assertNotNull(saveProduct);
        assertEquals("Laptop", saveProduct.getProductName());
        assertEquals(50000.0, saveProduct.getPrice());

        verify(productRepository,times(1)).save(product);
    }


    @Test
    public void getProductTest(){
        Product product = new Product();
        product.setId(2L);
        product.setProductName("Mobile");
        product.setPrice(20000.0f);

        when(productRepository.findById(product.getId())).thenReturn(Optional.of(product));

        Product result = productService.getProduct(1L);
        assertNotNull(result);
        assertEquals(1L, result.getId());
        assertEquals("Mobile", result.getProductName());

        verify(productRepository, times(1))
                .findById(1L);
    }

}
