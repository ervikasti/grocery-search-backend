package com.grocerysearch.grocery.service;


import com.grocerysearch.grocery.config.ApplicationConfig;
import com.grocerysearch.grocery.model.Product;
import com.grocerysearch.grocery.model.ProductSearch;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.client.HttpComponentsClientHttpRequestFactory;
import org.springframework.stereotype.Service;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.springframework.web.util.UriComponentsBuilder;

import java.net.URI;
import java.time.Duration;
import java.util.*;

@Service(value = "swiggy")
public class SearchServiceImpl implements SearchService{


    @Override
    public List<Product> getProduct(ProductSearch productSearch) {
        /**
         * Selenium Business Logic
         */
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--headless=new");
        WebDriver driver =  new ChromeDriver(options);
        final UriComponentsBuilder uriComponentsBuilder = UriComponentsBuilder.fromUriString("https://www.swiggy.com").path("instamart/search")
                .queryParam("custom_back",true).queryParam("query",productSearch.getName()).queryParam("lat",productSearch.getLatitude()).queryParam("lng",productSearch.getLongitude());
//
        URI url = uriComponentsBuilder.build().toUri();
//       get the link
        driver.get(url.toString());




        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(100));
        wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(By.className("_179Mx")));



        List<Product> products = new ArrayList<>();

        // Locate product containers
        List<WebElement> productContainers = driver.findElements(By.cssSelector("._179Mx"));

        // Limit to 10 products if available
        int limit = Math.min(productContainers.size(), 10);
//        System.out.println(productContainers.size());

        String productName[] = new String[6];
        String imageUrl[] = new String[6];
        String mrp[] = new String[6];
        String weight[] = new String[6];

            for (int i = 0; i < limit; i++) {
                WebElement container = productContainers.get(i);

                // Extract product name
                //        // Locate product names
                List<WebElement> productNames = container.findElements(By.className("novMV"));
                int productLimit = Math.min(productNames.size(), 6);

//                System.out.println("Product Name: " + productLimit);
                for (int indexp = 0; indexp < productLimit; indexp++) {
//                    System.out.println(productNames.get(indexp).getText());
                    productName[indexp] = productNames.get(indexp).getText();
                }


                // Extract image URL
                List<WebElement> imageUrls = container.findElements(By.cssSelector("div[role='button'] img"));
                int urlsLimit = Math.min(imageUrls.size(), 6);
//                System.out.println("Images size: "+ imageUrls.size());
//                String imageUrl = imageUrls.findElement(By.tagName("img")).getAttribute("src");

                for (int indexU = 0; indexU < urlsLimit; indexU++) {
//                    System.out.println(imageUrls.get(indexU).getAttribute("src"));
                    imageUrl[indexU] = imageUrls.get(indexU).getAttribute("src");
                }


//                // Extract prices
                List<WebElement> mrpList = container.findElements(By.cssSelector("div[data-testid='itemMRPPrice'] > *:first-child"));
                int mrpLimit = Math.min(productNames.size(), 6);

                for (int indexMrp = 0; indexMrp < mrpLimit; indexMrp++) {
//                    System.out.println(mrpList.get(indexMrp).getText());
                    mrp[indexMrp] = mrpList.get(indexMrp).getText();
                }


                //Extract Weight
                List<WebElement> weightList = container.findElements((By.cssSelector(".FqnWn > *:first-child")));
                int weightLimit = Math.min(weightList.size(), 6);

                for (int indexOfWeight = 0; indexOfWeight < weightLimit; indexOfWeight++) {
//                    System.out.println("Weight:" + weightList.get(indexOfWeight).getText());
                    weight[indexOfWeight] = weightList.get(indexOfWeight).getText();
                }


//      }      object creation
            }
        String platform = "Swiggy";
        for (int i = 0; i < 6; i++) {

            Product pro = new Product(productName[i],imageUrl[i],mrp[i],weight[i], platform);
            products.add(pro);
        }


        driver.quit();
        return products;
    }

//    @Override
//    public String getPlatform() {
//        return "swiggy";
//    }
}
