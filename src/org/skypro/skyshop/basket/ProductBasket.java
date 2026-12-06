package org.skypro.skyshop.basket;

import org.skypro.skyshop.product.Product;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

public class ProductBasket {
    private final LinkedList<Product> products;

    public ProductBasket() {
        this.products = new LinkedList<>();
    }

    // Сообщение «Невозможно добавить продукт» больше не нужно:
    // список не имеет фиксированного размера.
    public void addProduct(Product product) {
        if (product == null) {
            return;
        }
        products.add(product);
    }

    public int getTotalCost() {
        int total = 0;
        for (Product product : products) {
            total += product.getPrice();
        }
        return total;
    }

    public void printBasket() {
        if (products.isEmpty()) {
            System.out.println("в корзине пусто");
            return;
        }
        int specialCount = 0;
        for (Product product : products) {
            System.out.println(product);
            if (product.isSpecial()) {
                specialCount++;
            }
        }
        System.out.println("Итого: " + getTotalCost());
        System.out.println("Специальных товаров: " + specialCount);
    }

    public boolean containsProductByName(String name) {
        for (Product product : products) {
            if (product.getName().equals(name)) {
                return true;
            }
        }
        return false;
    }

    /**
     * Удаляет ВСЕ продукты с переданным именем.
     * Возвращает список удалённых продуктов (включая дубликаты).
     * Если продуктов с таким именем нет — возвращает пустой список.
     */
    public List<Product> removeProductsByName(String name) {
        List<Product> removed = new ArrayList<>();
        Iterator<Product> iterator = products.iterator();
        while (iterator.hasNext()) {
            Product product = iterator.next();
            if (product.getName().equals(name)) {
                removed.add(product);
                iterator.remove(); // безопасное удаление прямо во время обхода
            }
        }
        return removed;
    }

    public void clearBasket() {
        products.clear();
    }
}
