package com.grocerysearch.grocery.model;

import java.util.List;

public class ProductSearch {
    private double latitude;
    private double longitude;
    private List<String> serviceProvider;
    private String name;

    public String getName() {
        return name;
    }

    @Override
    public String toString() {
        return "\n ProductSearch: \n{ \n" +
                "latitude=" + latitude +
                ",\n longitude=" + longitude +
                ", \nserviceProvider=" + serviceProvider +
                ", \nname='" + name + '\'' +
                "\n}";
    }

    public void setName(String name) {
        this.name = name;
    }

    public List<String> getServiceProvider() {
        return serviceProvider;
    }

    public void setServiceProvider(List<String> serviceProvider) {
        this.serviceProvider = serviceProvider;
    }

    // Getters and setters
    public double getLatitude() { return latitude; }
    public void setLatitude(double latitude) { this.latitude = latitude; }
    public double getLongitude() { return longitude; }
    public void setLongitude(double longitude) { this.longitude = longitude; }
}
