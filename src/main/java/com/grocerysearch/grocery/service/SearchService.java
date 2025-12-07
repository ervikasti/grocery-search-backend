package com.grocerysearch.grocery.service;
import com.grocerysearch.grocery.model.Product;
import com.grocerysearch.grocery.model.ProductSearch;

import java.util.List;

public interface SearchService {

//    public String getPlatform();
    public List<Product> getProduct(ProductSearch productSearch);

//    public  void setLocation(LocationRequest locationRequest);
}
