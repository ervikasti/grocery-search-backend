package com.grocerysearch.grocery.model;

import com.google.j2objc.annotations.Property;
import lombok.Data;

@Data
public class Product {


    @Property("productName")
    String name;

    String imageUrl;

    String mrp;

    String weight;

    String platform;

    public Product() {
    }



    public Product(String name, String imageUrl, String link, String weight, String platform) {
        this.name = name;
        this.imageUrl = imageUrl;
        this.mrp = link;
        this.weight = weight;
        this.platform = platform;
    }

    public Product(String name) {
        this.name = name;
    }

    public String getWeight() {
        return weight;
    }

    public void setWeight(String weight) {
        this.weight = weight;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getImageUrl() {
        return imageUrl;
    }

    public void setImageUrl(String imageUrl) {
        this.imageUrl = imageUrl;
    }

    public String getMrp() {
        return mrp;
    }

    public void setMrp(String mrp) {
        this.mrp = mrp;
    }

    public String getPlatform() {
        return platform;
    }

    public void setPlatform(String platform) {
        this.platform = platform;
    }
}