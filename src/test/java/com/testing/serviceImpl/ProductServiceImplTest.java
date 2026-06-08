package com.testing.serviceImpl;

import org.junit.jupiter.api.*;

public class ProductServiceImplTest {

    @BeforeAll
    public static void init(){
        System.out.println("This function is beforeAll");
    }

    @BeforeEach
    public void beforeAllFunction(){
        System.out.println("This function is BeforeEach");
    }

    @AfterEach
    public  void afterEachFunction(){
        System.out.println("This function is afterEach");
    }

    @Test
    public void addNumberTest(){

        ProductServiceImpl productService = new ProductServiceImpl();
        int result =productService.addNumber(12,2);
        int except = 14;

        Assertions.assertEquals(except,result);
    }

    @AfterAll
    public static void afterAll(){
        System.out.println("This function is afterAll");
    }
}
