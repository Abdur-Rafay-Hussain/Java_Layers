package com.API.WEB_PRACTICE;

public class Products {
    int id;
    String Name;
    Products(int id,String Name) {
        this.id = id;
        this.Name = Name;
    }
    public int getId() {
        return id;
    }
    public String getName() {
        return Name;
    }
    @Override
    public String toString() {
        return "id=" + id + ", name='" + Name ;
    }
}
