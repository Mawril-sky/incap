package org.skypro.skyshop.basket;

import org.skypro.skyshop.product.Product;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ProductBasket {
    // Ключ — имя продукта, значение — список продуктов с этим именем
    private final Map<String, List<Product>> products;

    public ProductBasket() {
        this.products = new HashMap<>();
    }

    public void addProduct(Product product) {
        if (product == null) {
            return;
        }
        // Если списка по такому имени ещё нет — создаём его на месте
        products.computeIfAbsent(product.getName(), k -> new ArrayList<>()).add(product);
    }

    public int getTotalCost() {
        int total = 0;
        for (List<Product> productList : products.values()) {
            for (Product product : productList) {
                total += product.getPrice();
            }
        }
        return total;
    }

    public void printBasket() {
        if (products.isEmpty()) {
            System.out.println("в корзине пусто");
            return;
        }
        int specialCount = 0;
        // Перебираем списки из мапы, затем каждый список вложенным циклом
        for (List<Product> productList : products.values()) {
            for (Product product : productList) {
                System.out.println(product);
                if (product.isSpecial()) {
                    specialCount++;
                }
            }
        }
        System.out.println("Итого: " + getTotalCost());
        System.out.println("Специальных товаров: " + specialCount);
    }

    public boolean containsProductByName(String name) {
        return products.containsKey(name);
    }

    /**
     * Удаляет ВСЕ продукты с переданным именем.
     * Возвращает список удалённых продуктов (включая дубликаты),
     * либо пустой список, если продуктов с таким именем нет.
     */
    public List<Product> removeProductsByName(String name) {
        // remove по ключу возвращает весь список продуктов с этим именем
        List<Product> removed = products.remove(name);
        if (removed == null) {
            return Collections.emptyList();
        }
        return removed;
    }

    public void clearBasket() {
        products.clear();
    }
}
