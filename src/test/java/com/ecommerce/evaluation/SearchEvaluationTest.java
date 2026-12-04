
package com.ecommerce.evaluation;

import com.ecommerce.model.Product;
import com.ecommerce.search.BM25Search;
import org.junit.jupiter.api.Test;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class SearchEvaluationTest {

    private static final int K = 5;

    @Test
    void compareSearchAlgorithms() {

        List<Product> products = EvaluationDataset.getProducts();

        KeywordSearch keywordSearch = new KeywordSearch();
        BM25Search bm25Search = new BM25Search();
        SearchEvaluator evaluator = new SearchEvaluator();

        // Manually assigned relevant product IDs for each query
        Map<String, Set<Integer>> judgments = new LinkedHashMap<>();

        // Original queries
        judgments.put("wireless headphones", Set.of(1, 3));
        judgments.put("gaming mouse", Set.of(6));
        judgments.put("mechanical keyboard", Set.of(7));
        judgments.put("laptop backpack", Set.of(13));
        judgments.put("portable storage", Set.of(14, 15));
        judgments.put("fast phone charger", Set.of(16, 17, 18));
        judgments.put("bluetooth speaker", Set.of(21));
        judgments.put("video recording microphone", Set.of(23));
        judgments.put("computer monitor", Set.of(10, 11));
        judgments.put("wireless charger", Set.of(18));

        // Additional queries
        judgments.put("wifi router", Set.of(26));
        judgments.put("ethernet cable", Set.of(28));
        judgments.put("gaming laptop", Set.of(31));
        judgments.put("graphics card", Set.of(33));
        judgments.put("computer memory", Set.of(35));
        judgments.put("digital camera", Set.of(40));
        judgments.put("laser printer", Set.of(43));
        judgments.put("gaming controller", Set.of(45));
        judgments.put("external hard drive", Set.of(48));
        judgments.put("smartwatch fitness tracker", Set.of(51, 52));

        double keywordPrecision = 0;
        double keywordRecall = 0;
        double keywordNdcg = 0;

        double bm25Precision = 0;
        double bm25Recall = 0;
        double bm25Ndcg = 0;

        System.out.println("\n========== SEARCH EVALUATION ==========");

        for (Map.Entry<String, Set<Integer>> entry : judgments.entrySet()) {

            String query = entry.getKey();
            Set<Integer> relevantIds = entry.getValue();

            List<Product> keywordResults =
                    keywordSearch.searchProducts(products, query);

            List<Product> bm25Results =
                    bm25Search.searchProducts(products, query);

            System.out.println("\nTop 5 Keyword Search Results:");

            for (int i = 0; i < Math.min(K, keywordResults.size()); i++) {
                Product product = keywordResults.get(i);

                System.out.println(
                        (i + 1) + ". ID: " + product.getProductId()
                                + " | " + product.getProductName());
            }

            System.out.println("\nTop 5 BM25 Results:");

            for (int i = 0; i < Math.min(K, bm25Results.size()); i++) {
                Product product = bm25Results.get(i);

                System.out.println(
                        (i + 1) + ". ID: " + product.getProductId()
                                + " | " + product.getProductName());
            }

            double kp = evaluator.precisionAtK(
                    keywordResults, relevantIds, K);

            double kr = evaluator.recallAtK(
                    keywordResults, relevantIds, K);

            double kn = evaluator.ndcgAtK(
                    keywordResults, relevantIds, K);

            double bp = evaluator.precisionAtK(
                    bm25Results, relevantIds, K);

            double br = evaluator.recallAtK(
                    bm25Results, relevantIds, K);

            double bn = evaluator.ndcgAtK(
                    bm25Results, relevantIds, K);

            keywordPrecision += kp;
            keywordRecall += kr;
            keywordNdcg += kn;

            bm25Precision += bp;
            bm25Recall += br;
            bm25Ndcg += bn;

            System.out.printf("%nQuery: %s%n", query);

            System.out.printf(
                    "Keyword Search -> P@5: %.3f | R@5: %.3f | nDCG@5: %.3f%n",
                    kp, kr, kn);

            System.out.printf(
                    "BM25 Search    -> P@5: %.3f | R@5: %.3f | nDCG@5: %.3f%n",
                    bp, br, bn);
        }

        int totalQueries = judgments.size();

        System.out.println("\n========== AVERAGE RESULTS ==========");

        System.out.printf(
                "Keyword Search -> P@5: %.3f | R@5: %.3f | nDCG@5: %.3f%n",
                keywordPrecision / totalQueries,
                keywordRecall / totalQueries,
                keywordNdcg / totalQueries);

        System.out.printf(
                "BM25 Search    -> P@5: %.3f | R@5: %.3f | nDCG@5: %.3f%n",
                bm25Precision / totalQueries,
                bm25Recall / totalQueries,
                bm25Ndcg / totalQueries);
    }
}
