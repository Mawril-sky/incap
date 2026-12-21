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

import java.util.List;
import java.util.TreeMap;

public class App {
    public static void main(String[] args) {
        // ---------- Корзина (демонстрация без изменений) ----------
        ProductBasket basket = new ProductBasket();
        basket.addProduct(new SimpleProduct("Яблоко", 50));
        basket.addProduct(new SimpleProduct("Яблоко", 55)); // дубликат по имени
        basket.addProduct(new DiscountedProduct("Ноутбук", 1000, 20));
        basket.addProduct(new FixPriceProduct("Скрепка"));

        System.out.println("Корзина до удаления:");
        basket.printBasket();

        List<Product> removed = basket.removeProductsByName("Яблоко");
        System.out.println("Удалённые продукты: " + removed);

        System.out.println("Корзина после удаления:");
        basket.printBasket();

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
        Article bananaArticle = new Article(
                "Ананасовый обзор",
                "Ананас — тропический фрукт с ярким вкусом."
        );

        SearchEngine engine = new SearchEngine();
        engine.add(new SimpleProduct("Яблоко", 50));
        engine.add(new DiscountedProduct("Ноутбук", 1000, 20));
        engine.add(new FixPriceProduct("Скрепка"));
        engine.add(appleArticle);
        engine.add(laptopArticle);
        engine.add(bananaArticle);

        printResults(engine, "яблоко");
        printResults(engine, "ноутбук");
        printResults(engine, "ананас");
        printResults(engine, "скрепка");

        // ---------- Поиск лучшего результата ----------
        try {
            Searchable best = engine.findBestResult("яблоко");
            System.out.println("Лучший результат: " + best.getStringRepresentation());
        } catch (BestResultNotFound e) {
            System.out.println(e.getMessage());
        }
    }

    private static void printResults(SearchEngine engine, String query) {
        System.out.println("Поиск: \"" + query + "\"");
        TreeMap<String, Searchable> results = engine.search(query);
        if (results.isEmpty()) {
            System.out.println("  Ничего не найдено");
        } else {
            // values() отдаёт объекты в порядке отсортированных ключей — по алфавиту
            for (Searchable result : results.values()) {
                System.out.println("  " + result.getStringRepresentation());
            }
        }
        System.out.println();
    }
}
