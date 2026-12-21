package org.skypro.skyshop.search;

import java.util.LinkedList;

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
     * Возвращает ВСЕ подходящие результаты (а не первые пять, как раньше).
     */
    public LinkedList<Searchable> search(String query) {
        LinkedList<Searchable> results = new LinkedList<>();
        for (Searchable searchable : searchables) {
            if (searchable.getSearchTerm().contains(query)) {
                results.add(searchable);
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
