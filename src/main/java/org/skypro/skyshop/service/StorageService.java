package org.skypro.skyshop.service;

import org.skypro.skyshop.model.article.Article;
import org.skypro.skyshop.model.product.DiscountedProduct;
import org.skypro.skyshop.model.product.FixPriceProduct;
import org.skypro.skyshop.model.product.Product;
import org.skypro.skyshop.model.product.SimpleProduct;
import org.skypro.skyshop.model.search.Searchable;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class StorageService {
    private final Map<UUID, Product> storageProduct;
    private final Map<UUID, Article> storageArticle;

    public StorageService() {
        this.storageProduct = new HashMap<>();
        Product product1 = new SimpleProduct("молоко", 125.0, UUID.randomUUID());
        Product product2 = new SimpleProduct("яйцо 10 шт.", 90.0, UUID.randomUUID());
        Product product3 = new DiscountedProduct("мороженое", 80.0, 20, UUID.randomUUID());
        Product product4 = new FixPriceProduct("кофе молотый", UUID.randomUUID());
        Product product5 = new DiscountedProduct("яйцо 20 шт", 180, 10, UUID.randomUUID());
        Product product6 = new SimpleProduct("хлеб", 55.0, UUID.randomUUID());
        storageProduct.put(product1.getID(), product1);
        storageProduct.put(product2.getID(), product2);
        storageProduct.put(product3.getID(), product3);
        storageProduct.put(product4.getID(), product4);
        storageProduct.put(product5.getID(), product5);
        storageProduct.put(product6.getID(), product6);
        this.storageArticle = new HashMap<>();

        Article articleCoffe = new Article("кофе ", "бодрит с утра", UUID.randomUUID());
        Article articleEggs = new Article("куриное яйцо",
                "продукт подходит для завтрака", UUID.randomUUID());
        Article articleCream = new Article("Увлажняющий крем",
                "Крем хорошо увлажняет кожу, что делает ее увлаженной.", UUID.randomUUID());
        Article articleGel = new Article("Увлажняющий гель",
                "Гель хорошо увлажняет кожу", UUID.randomUUID());
        Article articleLipstik = new Article("Увлажняющая помада",
                "Помамада хорошо наносится ", UUID.randomUUID());
        storageArticle.put(articleCoffe.getID(), articleCoffe);
        storageArticle.put(articleEggs.getID(), articleEggs);
        storageArticle.put(articleCream.getID(), articleCream);
        storageArticle.put(articleGel.getID(), articleGel);
        storageArticle.put(articleLipstik.getID(), articleLipstik);
    }

    public Collection<Product> getStorageProduct() {
        return storageProduct.values();
    }

    public Collection<Article> getStorageArticle() {
        return storageArticle.values();
    }

    public Collection<Searchable> getSearchables() {
        Collection<Searchable> searchables = new ArrayList<>();
        searchables.addAll(storageArticle.values());
        searchables.addAll(storageProduct.values());
        return searchables;
    }


}
