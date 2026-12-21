package org.skypro.skyshop.search;

import java.util.LinkedList;
import java.util.TreeMap;

public class SearchEngine {
    private final LinkedList<Searchable> searchables;

    public SearchEngine() {
        this.searchables = new LinkedList<>();
    }

    public void add(Searchable searchable) {
        if (searchable == null) {
            return;
        }
        searchables.add(searchable);
    }

    /**
     * Возвращает TreeMap: ключ — имя объекта, значение — сам объект.
     * Каждый ключ уникален, результаты отсортированы по имени.
     */
    public TreeMap<String, Searchable> search(String query) {
        TreeMap<String, Searchable> results = new TreeMap<>();
        for (Searchable searchable : searchables) {
            if (searchable.getSearchTerm().contains(query)) {
                results.put(searchable.getName(), searchable);
            }
        }
        return results;
    }

    public Searchable findBestResult(String search) throws BestResultNotFound {
        Searchable best = null;
        int bestCount = 0;

        for (Searchable searchable : searchables) {
            String term = searchable.getSearchTerm();
            int occurrences = countOccurrences(term, search);
            if (occurrences > bestCount) {
                best = searchable;
                bestCount = occurrences;
            }
        }

        if (best == null) {
            throw new BestResultNotFound(search);
        }
        return best;
    }

    private int countOccurrences(String source, String pattern) {
        if (pattern == null || pattern.isEmpty()) {
            return 0;
        }
        int count = 0;
        int index = 0;
        while ((index = source.indexOf(pattern, index)) != -1) {
            count++;
            index += pattern.length();
        }
        return count;
    }
}
