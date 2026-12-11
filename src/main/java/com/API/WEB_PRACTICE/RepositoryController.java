package com.API.WEB_PRACTICE;

import java.util.Arrays;
import java.util.List;

import org.springframework.stereotype.Component;

@Component 
public class RepositoryController {
    public List<Products> Products() {
        return  Arrays.asList(new Products(101, "Laptop"),new Products(102, "Desktop"),new Products(103, "Batteries"),new Products(104, "Chargers"));
    }
}
