package com.pratice;

import org.jsoup.*;
import org.jsoup.nodes.*;
import org.jsoup.select.*;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;


public class Scraper {
    public static List<Product> scraperProducts() {
        Document document;

        try{
            document = Jsoup
                    .connect("https://www.scrapingcourse.com/ecommerce/")
                    .userAgent("Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/124.0.0.0 Safari/537.36")
                    .header("Accept-Language", "*")
                    .get();
        } catch(IOException e){
            throw new RuntimeException(e);
        }

        Elements list = document.select("li.product");

        List<Product> products = new ArrayList<>();
        Elements productElem = document.select("li.product");

        for(Element productElems: productElem){
            Product product = new Product();
            product.setUrl(productElems.select("a").attr("href"));
            product.setImage(productElems.selectFirst("img").attr("src"));
            product.setName(productElems.selectFirst("h2").text());
            product.setPrice(productElems.selectFirst("span").text());

            products.add(product);
        }
        products.toString();
        return products;
    }
}
