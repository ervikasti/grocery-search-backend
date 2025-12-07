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
import org.openqa.selenium.devtools.DevTools;
import org.openqa.selenium.devtools.v129.emulation.Emulation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.client.HttpComponentsClientHttpRequestFactory;
import org.springframework.stereotype.Service;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.springframework.web.util.UriComponentsBuilder;

import java.net.URI;
import java.text.MessageFormat;
import java.time.Duration;
import java.util.*;

@Service(value = "zepto")
public class ZeptoImplementation implements SearchService {

    @Override
    public List<Product> getProduct(ProductSearch productSearch) {

        ChromeOptions options = new ChromeOptions();
        options.addArguments("--headless=new");
//        WebDriver driver =  new ChromeDriver(options);
        WebDriver driver =  new ChromeDriver();
        final UriComponentsBuilder uriComponentsBuilder = UriComponentsBuilder.fromUriString("https://www.zeptonow.com").path("/search")
                .queryParam("query",productSearch.getName()).queryParam("latitude",productSearch.getLatitude()).queryParam("longitude",productSearch.getLongitude());
//
        URI url = uriComponentsBuilder.build().toUri();
//       get the link
        driver.get(url.toString());



        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(100));
        wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(By.className("group")));



        List<Product> products = new ArrayList<>();

        // Locate product containers
        List<WebElement> productContainers = driver.findElements(By.cssSelector(".group"));

        // Limit to 10 products if available
        int limit = Math.min(productContainers.size(), 10);
        System.out.println(productContainers.size());

        String[] productName = new String[10];
        String[] imageUrl = new String[10];
        String[] mrp = new String[10];
        String[] weight = new String[10];

        for (int i = 0; i < limit; i++) {

            WebElement container = productContainers.get(i);

            // Extract product name
            //        // Locate product names
            List<WebElement> productNames = container.findElements(By.cssSelector("*[data-testid='product-card-name']"));

            int productLimit = Math.min(productNames.size(), 10);


            //
            for (int indexp = 0; indexp < productLimit; indexp++) {
                productName[i] = productNames.get(indexp).getText();
//                System.out.println("Product Name: " + productName[i]);
            }


            // Extract image URL
            List<WebElement> imageUrls = container.findElements(By.cssSelector("img[data-testid=\"product-card-image\"]"));
            int urlsLimit = Math.min(imageUrls.size(), 10);
//                System.out.println("Images size: "+ imageUrls.size());
//                String imageUrl = imageUrls.findElement(By.tagName("img")).getAttribute("src");

            for (int indexU = 0; indexU < urlsLimit; indexU++) {
//                    System.out.println(imageUrls.get(indexU).getAttribute("src"));
                imageUrl[i] = imageUrls.get(indexU).getAttribute("src");
            }
//
//
//                // Extract prices
            List<WebElement> mrpList = container.findElements(By.cssSelector("*[data-testid='product-card-price']"));
            int mrpLimit = Math.min(productNames.size(), 10);

            for (int indexMrp = 0; indexMrp < mrpLimit; indexMrp++) {
//                    System.out.println("MRP: "+mrpList.get(indexMrp).getText());
                mrp[i] = mrpList.get(indexMrp).getText();
            }

            //Extract Weight
            List<WebElement> weightList = container.findElements((By.cssSelector("*[data-testid='product-card-quantity']")));
            int weightLimit = Math.min(weightList.size(), 10);

            for (int indexOfWeight = 0; indexOfWeight < weightLimit; indexOfWeight++) {
//                    System.out.println("Weight:"+weightList.get(indexOfWeight).getText());
                weight[i] = weightList.get(indexOfWeight).getText();
            }

        }
        for (int k = 1; k < 10; k++) {
            String platform = "Zepto";
            Product pro = new Product(productName[k],imageUrl[k],mrp[k],weight[k],platform);
//            System.out.println(productName[k]);
            products.add(pro);
        }


//        driver.quit();
        return products;
    }


}
