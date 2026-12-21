package org.skypro.skyshop.search;

// checked-исключение: наследуется от Exception, а не RuntimeException
public class BestResultNotFound extends Exception {
    public BestResultNotFound(String search) {
        super("Для поискового запроса «" + search + "» не нашлось подходящего результата");
    }
}
