
package com.ecommerce.search;

import com.ecommerce.model.Product;
import java.util.*;

public class BM25Search {

    private static final double K1 = 1.5;
    private static final double B = 0.75;

    public BM25Search() {

    }

    // Convert text into searchable tokens
    private List<String> tokenize(String text) {

        if (text == null || text.isBlank()) {
            return Collections.emptyList();
        }

        String cleanedText = text
                .toLowerCase()
                .replaceAll("[^a-z0-9\\s]", " ")
                .trim();

        if (cleanedText.isEmpty()) {
            return Collections.emptyList();
        }

        return Arrays.asList(cleanedText.split("\\s+"));
    }

    // Calculate the frequency of each token
    private Map<String, Integer> calculateTermFrequency(
            List<String> tokens) {

        Map<String, Integer> termFrequency = new HashMap<>();

        for (String token : tokens) {

            termFrequency.put(
                    token,
                    termFrequency.getOrDefault(token, 0) + 1);
        }

        return termFrequency;
    }

    // Calculate how many documents contain each unique term
    private Map<String, Integer> calculateDocumentFrequency(
            List<Map<String, Integer>> documentTermFrequencies) {

        Map<String, Integer> documentFrequency = new HashMap<>();

        for (Map<String, Integer> termFrequency : documentTermFrequencies) {

            for (String term : termFrequency.keySet()) {

                documentFrequency.put(
                        term,
                        documentFrequency.getOrDefault(term, 0) + 1);
            }
        }

        return documentFrequency;
    }

    // Calculate Inverse Document Frequency
    private double calculateIDF(
            String term,
            int totalDocuments,
            Map<String, Integer> documentFrequency) {

        int frequency = documentFrequency.getOrDefault(term, 0);

        return Math.log(
                1 + (totalDocuments - frequency + 0.5)
                        / (frequency + 0.5));
    }

    // Calculate the number of tokens in a document
    private int calculateDocumentLength(List<String> tokens) {
        return tokens.size();
    }

    // Calculate average document length across all documents
    private double calculateAverageDocumentLength(
            List<List<String>> documents) {

        if (documents.isEmpty()) {
            return 0.0;
        }

        int totalLength = 0;

        for (List<String> document : documents) {
            totalLength += calculateDocumentLength(document);
        }

        return (double) totalLength / documents.size();
    }

    // Calculate the BM25 relevance score for a document
    private double calculateBM25Score(
            List<String> queryTokens,
            Map<String, Integer> documentTermFrequency,
            int documentLength,
            double averageDocumentLength,
            int totalDocuments,
            Map<String, Integer> documentFrequency) {

        if (totalDocuments == 0 || averageDocumentLength <= 0) {
            return 0.0;
        }

        double score = 0.0;

        for (String term : queryTokens) {

            int termFrequency = documentTermFrequency.getOrDefault(term, 0);

            if (termFrequency == 0) {
                continue;
            }

            double idf = calculateIDF(
                    term,
                    totalDocuments,
                    documentFrequency);

            double lengthNormalization = 1 - B + B * (documentLength / averageDocumentLength);

            double termScore = idf *
                    (termFrequency * (K1 + 1)) /
                    (termFrequency + K1 * lengthNormalization);

            score += termScore;
        }

        return score;
    }

    // Search products and return them ranked by BM25 relevance
    public List<Product> searchProducts(
            List<Product> products,
            String query) {

        if (products == null || products.isEmpty()) {
            return Collections.emptyList();
        }

        // Tokenize the search query and remove duplicate terms
        List<String> queryTokens = new ArrayList<>(
                new LinkedHashSet<>(tokenize(query)));

        if (queryTokens.isEmpty()) {
            return Collections.emptyList();
        }

        // Prepare product documents
        List<List<String>> documents = new ArrayList<>();

        List<Map<String, Integer>> documentTermFrequencies = new ArrayList<>();

        for (Product product : products) {

            String documentText = (product.getProductName() == null
                    ? ""
                    : product.getProductName())
                    + " "
                    + (product.getDescription() == null
                            ? ""
                            : product.getDescription());

            List<String> tokens = tokenize(documentText);

            documents.add(tokens);

            documentTermFrequencies.add(
                    calculateTermFrequency(tokens));
        }

        // Calculate document frequency
        Map<String, Integer> documentFrequency = calculateDocumentFrequency(
                documentTermFrequencies);

        // Calculate average document length
        double averageDocumentLength = calculateAverageDocumentLength(documents);

        int totalDocuments = documents.size();

        // Store product relevance scores
        Map<Integer, Double> scores = new HashMap<>();

        List<Product> rankedProducts = new ArrayList<>();

        for (int i = 0; i < products.size(); i++) {

            Product product = products.get(i);

            double score = calculateBM25Score(
                    queryTokens,
                    documentTermFrequencies.get(i),
                    documents.get(i).size(),
                    averageDocumentLength,
                    totalDocuments,
                    documentFrequency);

            if (score > 0) {

                scores.put(product.getProductId(), score);

                rankedProducts.add(product);
            }
        }

        // Sort products by descending BM25 score
        rankedProducts.sort((product1, product2) -> Double.compare(
                scores.get(product2.getProductId()),
                scores.get(product1.getProductId())));

        return rankedProducts;
    }

}
