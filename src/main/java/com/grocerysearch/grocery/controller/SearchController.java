package com.grocerysearch.grocery.controller;

import com.grocerysearch.grocery.model.Product;
import com.grocerysearch.grocery.model.ProductSearch;
import com.grocerysearch.grocery.service.SearchService;
import lombok.extern.slf4j.Slf4j;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/grocery")
@CrossOrigin("*")
@Slf4j
public class SearchController {
    Logger log= LoggerFactory.getLogger(SearchController.class);
    private final Map<String, SearchService> serviceMap;

    @Autowired
    public SearchController(Map<String, SearchService> serviceMap) {
        this.serviceMap = serviceMap;
    }

    //post imp
    @PostMapping(value = "/search", produces = MediaType.APPLICATION_JSON_VALUE, consumes = MediaType.APPLICATION_JSON_VALUE)
    public List<Product> getProduct(@RequestBody ProductSearch productSearch) {
        log.info("API call product search : {} ", productSearch);

        if(productSearch.getServiceProvider() ==null || productSearch.getServiceProvider().isEmpty()){
            throw new IllegalArgumentException("Invalid service Provider: ");

        }

//        // Aggregate results from all specified service providers
        List<Product> aggregatedProducts = productSearch.getServiceProvider().stream()
                .map(provider -> {
                    SearchService service = serviceMap.get(provider);
                    if (service == null) {
                        throw new IllegalArgumentException("Invalid service provider: " + provider);
                    }
                    return service.getProduct(productSearch); // Fetch products for each provider
                })
                .flatMap(List::stream) // Flatten the list of lists into a single list
                .toList(); // Collect the results into a single list

        return aggregatedProducts;
    }



//    SearchService service;

//    @PostMapping(value = "/search")
//    public ResponseEntity<String> setLocation(@RequestBody LocationRequest locationRequest){
//        double latitude = locationRequest.getLatitude();
//        double longitude = locationRequest.getLongitude();
//
//        return ResponseEntity.ok("Location saved successfully");
//    }

//    @GetMapping(value = "/search", produces = MediaType.APPLICATION_JSON_VALUE)
//    public List<Product> getProduct(@PathParam("name") String name, @RequestParam("serviceProvider") List<String> serviceProviders) {
////        SearchService service = serviceMap.get(serviceProvider);
//
//
//        if(serviceProviders ==null || serviceProviders.isEmpty()){
//            throw new IllegalArgumentException("Invalid service Provider: " + serviceProviders);
//
//        }
//
////        // Aggregate results from all specified service providers
//        List<Product> aggregatedProducts = serviceProviders.stream()
//                .map(provider -> {
//                    SearchService service = serviceMap.get(provider);
//                    if (service == null) {
//                        throw new IllegalArgumentException("Invalid service provider: " + provider);
//                    }
//                    return service.getProduct(name); // Fetch products for each provider
//                })
//                .flatMap(List::stream) // Flatten the list of lists into a single list
//                .toList(); // Collect the results into a single list
//
//        return aggregatedProducts;

//        // Group products by service provider
//        Map<String, List<Product>> groupedProducts = new HashMap<>();
//        for (String provider : serviceProviders) {
//            SearchService service = serviceMap.get(provider);
//            if (service == null) {
//                throw new IllegalArgumentException("Invalid service provider: " + provider);
//            }
//            groupedProducts.put(provider, service.getProduct(name));
//        }
//
//        return groupedProducts;
//}






}
