
package com.ecommerce.evaluation;

import com.ecommerce.model.Product;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class KeywordSearch {

    // Convert text into searchable tokens
    private List<String> tokenize(String text) {

        if (text == null || text.isBlank()) {
            return List.of();
        }

        String cleanedText = text
                .toLowerCase()
                .replaceAll("[^a-z0-9\\s]", " ")
                .trim();

        if (cleanedText.isEmpty()) {
            return List.of();
        }

        return Arrays.asList(cleanedText.split("\\s+"));
    }

    // Count how many unique query terms appear in a product
    private int countMatches(
            List<String> documentTokens,
            Set<String> queryTerms) {

        Set<String> documentTerms = new HashSet<>(documentTokens);

        int matches = 0;

        for (String term : queryTerms) {
            if (documentTerms.contains(term)) {
                matches++;
            }
        }

        return matches;
    }

    // Search products using simple keyword matching
    public List<Product> searchProducts(
            List<Product> products,
            String query) {

        if (products == null || products.isEmpty()
                || query == null || query.isBlank()) {
            return List.of();
        }

        Set<String> queryTerms = new HashSet<>(tokenize(query));

        if (queryTerms.isEmpty()) {
            return List.of();
        }

        List<Product> results = new ArrayList<>();

        for (Product product : products) {

            String documentText =
                    (product.getProductName() == null
                            ? ""
                            : product.getProductName())
                    + " "
                    + (product.getDescription() == null
                            ? ""
                            : product.getDescription());

            List<String> documentTokens = tokenize(documentText);

            int matchCount = countMatches(
                    documentTokens, queryTerms);

            if (matchCount > 0) {
                results.add(product);
            }
        }

        // Rank by the number of unique matching query terms
        results.sort(Comparator.comparingInt(
                (Product product) -> {

                    String documentText =
                            (product.getProductName() == null
                                    ? ""
                                    : product.getProductName())
                            + " "
                            + (product.getDescription() == null
                                    ? ""
                                    : product.getDescription());

                    return countMatches(
                            tokenize(documentText), queryTerms);
                }
        ).reversed());

        return results;
    }
}
