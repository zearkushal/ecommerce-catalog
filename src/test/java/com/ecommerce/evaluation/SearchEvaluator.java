
package com.ecommerce.evaluation;

import com.ecommerce.model.Product;

import java.util.List;
import java.util.Set;

public class SearchEvaluator {

    // Precision@K: Relevant results in top K / K
    public double precisionAtK(
            List<Product> results,
            Set<Integer> relevantIds,
            int k) {

        if (results == null || relevantIds == null || k <= 0) {
            return 0.0;
        }

        int relevantCount = 0;

        for (int i = 0; i < Math.min(k, results.size()); i++) {
            if (relevantIds.contains(results.get(i).getProductId())) {
                relevantCount++;
            }
        }

        return (double) relevantCount / k;
    }

    // Recall@K: Relevant results in top K / Total relevant products
    public double recallAtK(
            List<Product> results,
            Set<Integer> relevantIds,
            int k) {

        if (results == null || relevantIds == null
                || relevantIds.isEmpty() || k <= 0) {
            return 0.0;
        }

        int relevantCount = 0;

        for (int i = 0; i < Math.min(k, results.size()); i++) {
            if (relevantIds.contains(results.get(i).getProductId())) {
                relevantCount++;
            }
        }

        return (double) relevantCount / relevantIds.size();
    }

    // nDCG@K: Measures ranking quality using binary relevance
    public double ndcgAtK(
            List<Product> results,
            Set<Integer> relevantIds,
            int k) {

        if (results == null || relevantIds == null
                || relevantIds.isEmpty() || k <= 0) {
            return 0.0;
        }

        double dcg = 0.0;

        for (int i = 0; i < Math.min(k, results.size()); i++) {

            int productId = results.get(i).getProductId();

            if (relevantIds.contains(productId)) {
                int rank = i + 1;
                dcg += 1.0 / (Math.log(rank + 1) / Math.log(2));
            }
        }

        double idcg = 0.0;

        int idealRelevantCount = Math.min(relevantIds.size(), k);

        for (int i = 0; i < idealRelevantCount; i++) {
            int rank = i + 1;
            idcg += 1.0 / (Math.log(rank + 1) / Math.log(2));
        }

        return idcg == 0.0 ? 0.0 : dcg / idcg;
    }
}
