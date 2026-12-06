package org.skypro.skyshop.search;

public class SearchEngine {
    private final Searchable[] searchables;
    private int count;

    public SearchEngine(int capacity) {
        this.searchables = new Searchable[capacity];
        this.count = 0;
    }

    public void add(Searchable searchable) {
        if (searchable == null || count == searchables.length) {
            return;
        }
        searchables[count++] = searchable;
    }

    public Searchable[] search(String query) {
        Searchable[] results = new Searchable[5];
        int found = 0;
        for (int i = 0; i < searchables.length && found < 5; i++) {
            Searchable searchable = searchables[i];
            if (searchable == null) {
                continue;
            }
            if (searchable.getSearchTerm().contains(query)) {
                results[found++] = searchable;
                if (found == 5) {
                    break;
                }
            }
        }
        return results;
    }

    /**
     * Находит объект, в searchTerm которого строка search
     * встречается наибольшее число раз.
     */
    public Searchable findBestResult(String search) throws BestResultNotFound {
        Searchable best = null;
        int bestCount = 0;

        for (int i = 0; i < count; i++) {
            String term = searchables[i].getSearchTerm();
            int occurrences = countOccurrences(term, search);
            if (occurrences > bestCount) {
                best = searchables[i];
                bestCount = occurrences;
            }
        }

        if (best == null) {
            throw new BestResultNotFound(search);
        }
        return best;
    }

    // Подсчёт количества вхождений подстроки в строку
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
