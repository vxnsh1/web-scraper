package com.pratice;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<Product> products = Scraper.scraperProducts();
        for (Product p : products) {
            System.out.println(p);
        }
    }
}
