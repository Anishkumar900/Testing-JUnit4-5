package com.testing.serviceImpl;

import org.springframework.stereotype.Service;

@Service
public class ProductServiceImpl {

    public int addNumber(int a,int b){
        return a+b;
    }
    public int productNumber(int a,int b){
        return a*b;
    }
    public int addOfAllNumber(int ...number){
        int sum=0;
        for(int i:number){
            sum+=1;
        }
        return sum;
    }


}
