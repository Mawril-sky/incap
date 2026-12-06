package org.skypro.skyshop;

import org.skypro.skyshop.article.Article;
import org.skypro.skyshop.basket.ProductBasket;
import org.skypro.skyshop.product.DiscountedProduct;
import org.skypro.skyshop.product.FixPriceProduct;
import org.skypro.skyshop.product.Product;
import org.skypro.skyshop.product.SimpleProduct;
import org.skypro.skyshop.search.BestResultNotFound;
import org.skypro.skyshop.search.SearchEngine;
import org.skypro.skyshop.search.Searchable;

public class App {
    public static void main(String[] args) {
        // ---------- Демонстрация проверок в конструкторах ----------
        System.out.println("Проверка валидации продуктов:");

        try {
            Product badName = new SimpleProduct("   ", 100);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }

        try {
            Product badPrice = new SimpleProduct("Молоко", 0);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }

        try {
            Product badBase = new DiscountedProduct("Телевизор", -500, 10);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }

        try {
            Product badDiscount = new DiscountedProduct("Телевизор", 500, 150);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }

        System.out.println();

        // ---------- Обычная работа корзины ----------
        Product apple = new SimpleProduct("Яблоко", 50);
        Product laptop = new DiscountedProduct("Ноутбук", 1000, 20);
        Product paperclip = new FixPriceProduct("Скрепка");

        ProductBasket basket = new ProductBasket();
        basket.addProduct(apple);
        basket.addProduct(laptop);
        basket.addProduct(paperclip);
        basket.printBasket();

        // ---------- Статьи ----------
        Article appleArticle = new Article(
                "Польза яблок",
                "Яблоко — один из самых полезных фруктов. В нём много витаминов."
        );
        Article laptopArticle = new Article(
                "Как выбрать ноутбук",
                "Ноутбук стоит выбирать по процессору, объёму памяти и весу."
        );

        // ---------- Движок поиска ----------
        SearchEngine engine = new SearchEngine(10);
        engine.add(apple);
        engine.add(laptop);
        engine.add(paperclip);
        engine.add(appleArticle);
        engine.add(laptopArticle);

        // ---------- Новый метод поиска: объект существует ----------
        System.out.println("Поиск лучшего результата:");
        try {
            Searchable best = engine.findBestResult("ноутбук");
            System.out.println("Лучший результат: " + best.getStringRepresentation());
        } catch (BestResultNotFound e) {
            System.out.println(e.getMessage());
        }

        try {
            Searchable best = engine.findBestResult("яблоко");
            System.out.println("Лучший результат: " + best.getStringRepresentation());
        } catch (BestResultNotFound e) {
            System.out.println(e.getMessage());
        }

        // ---------- Новый метод поиска: объект не существует ----------
        try {
            Searchable best = engine.findBestResult("ананас");
            System.out.println("Лучший результат: " + best.getStringRepresentation());
        } catch (BestResultNotFound e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }
}
