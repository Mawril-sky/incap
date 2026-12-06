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

import java.util.LinkedList;
import java.util.List;

public class App {
    public static void main(String[] args) {
        // ---------- Корзина ----------
        ProductBasket basket = new ProductBasket();
        basket.addProduct(new SimpleProduct("Яблоко", 50));
        basket.addProduct(new SimpleProduct("Яблоко", 55)); // дубликат по имени
        basket.addProduct(new DiscountedProduct("Ноутбук", 1000, 20));
        basket.addProduct(new FixPriceProduct("Скрепка"));

        System.out.println("Корзина до удаления:");
        basket.printBasket();

        // Удаление существующего продукта
        List<Product> removed = basket.removeProductsByName("Яблоко");
        System.out.println("Удалённые продукты: " + removed);

        System.out.println("Корзина после удаления:");
        basket.printBasket();

        // Удаление несуществующего продукта
        List<Product> notRemoved = basket.removeProductsByName("Ананас");
        if (notRemoved.isEmpty()) {
            System.out.println("Список пуст");
        }

        System.out.println("Корзина после попытки удалить несуществующий продукт:");
        basket.printBasket();

        // ---------- Поиск ----------
        Article appleArticle = new Article(
                "Польза яблок",
                "Яблоко — один из самых полезных фруктов. В нём много витаминов."
        );
        Article laptopArticle = new Article(
                "Как выбрать ноутбук",
                "Ноутбук стоит выбирать по процессору, объёму памяти и весу."
        );

        SearchEngine engine = new SearchEngine();
        engine.add(new SimpleProduct("Яблоко", 50));
        engine.add(new DiscountedProduct("Ноутбук", 1000, 20));
        engine.add(appleArticle);
        engine.add(laptopArticle);

        // Поиск теперь возвращает список всех результатов
        System.out.println();
        printResults(engine, "яблоко");
        printResults(engine, "ноутбук");
        printResults(engine, "ананас");

        // ---------- Поиск лучшего результата (из прошлой домашки) ----------
        try {
            Searchable best = engine.findBestResult("яблоко");
            System.out.println("Лучший результат: " + best.getStringRepresentation());
        } catch (BestResultNotFound e) {
            System.out.println(e.getMessage());
        }
    }

    private static void printResults(SearchEngine engine, String query) {
        System.out.println("Поиск: \"" + query + "\"");
        LinkedList<Searchable> results = engine.search(query);
        if (results.isEmpty()) {
            System.out.println("  Ничего не найдено");
        } else {
            for (Searchable result : results) {
                System.out.println("  " + result.getStringRepresentation());
            }
        }
        System.out.println();
    }
}
