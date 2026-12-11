package com.API.WEB_PRACTICE;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service 
public class ServiceController {
    @Autowired 
    private RepositoryController controller;
    public List<Products> getProducts() {
        return controller.Products();
    }
    public String ByTd(int prodId) {
        return controller.Products().stream().filter(p -> p.getId() == prodId).findFirst().orElse(null).toString();
    }
}
