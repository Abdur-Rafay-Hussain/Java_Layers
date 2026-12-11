package com.API.WEB_PRACTICE;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController 
public class HomeController {
    @Autowired 
    private ServiceController serviceController;
    @RequestMapping ("/")
    public String home() {
        return "Welcome to my Website!!.";
    }
    @RequestMapping ("/Products")
    public List<Products> getProducts() {
        return serviceController.getProducts();
    }
    @RequestMapping ("/Products/{prodId}")
    public String ProductById(@PathVariable int prodId) {
        return serviceController.ByTd(prodId);
    }
    @RequestMapping ("/about")
    public String about() {
        return "About Website.";
    }
}