import java.util.*;

public class RecommendationSystem {

    // ─────────────────────────────────────────────
    // Sample Data: user → (product → rating 1-5)
    // ─────────────────────────────────────────────
    static Map<String, Map<String, Double>> buildRatingMatrix() {
        Map<String, Map<String, Double>> matrix = new LinkedHashMap<>();

        matrix.put("Alice",   Map.of("Java Book", 5.0, "Python Book", 4.0, "ML Course", 3.0, "Web Dev", 2.0));
        matrix.put("Bob",     Map.of("Java Book", 4.0, "Python Book", 5.0, "ML Course", 4.0, "Cloud", 3.0));
        matrix.put("Charlie", Map.of("Java Book", 2.0, "Web Dev", 5.0, "Cloud", 4.0, "DevOps", 5.0));
        matrix.put("Diana",   Map.of("Python Book", 5.0, "ML Course", 5.0, "Data Science", 4.0, "Cloud", 3.0));
        matrix.put("Eve",     Map.of("Java Book", 3.0, "Python Book", 4.0, "Data Science", 5.0, "ML Course", 4.0));
        // Target user – we will recommend products for Bharath
        matrix.put("Bharath", Map.of("Java Book", 5.0, "Python Book", 3.0, "Web Dev", 1.0));

        return matrix;
    }

    // ─────────────────────────────────────────────
    // Cosine Similarity between two users
    // ─────────────────────────────────────────────
    static double cosineSimilarity(Map<String, Double> user1, Map<String, Double> user2) {
        double dotProduct = 0, norm1 = 0, norm2 = 0;

        // Only consider products rated by BOTH users (intersection)
        for (String product : user1.keySet()) {
            if (user2.containsKey(product)) {
                dotProduct += user1.get(product) * user2.get(product);
            }
            norm1 += Math.pow(user1.get(product), 2);
        }
        for (double rating : user2.values()) {
            norm2 += Math.pow(rating, 2);
        }

        if (norm1 == 0 || norm2 == 0) return 0;
        return dotProduct / (Math.sqrt(norm1) * Math.sqrt(norm2));
    }

    // ─────────────────────────────────────────────
    // Find top-N most similar users to the target
    // ─────────────────────────────────────────────
    static List<String> findNeighbours(String targetUser,
                                       Map<String, Map<String, Double>> matrix,
                                       int topN) {
        Map<String, Double> similarities = new HashMap<>();
        Map<String, Double> targetRatings = matrix.get(targetUser);

        for (Map.Entry<String, Map<String, Double>> entry : matrix.entrySet()) {
            String user = entry.getKey();
            if (user.equals(targetUser)) continue;
            double sim = cosineSimilarity(targetRatings, entry.getValue());
            similarities.put(user, sim);
        }

        // Sort by similarity descending
        List<String> sorted = new ArrayList<>(similarities.keySet());
        sorted.sort((a, b) -> Double.compare(similarities.get(b), similarities.get(a)));

        System.out.println("\n[SIMILARITY SCORES for " + targetUser + "]");
        for (String u : sorted) {
            System.out.printf("  %-10s → %.4f%n", u, similarities.get(u));
        }

        return sorted.subList(0, Math.min(topN, sorted.size()));
    }

    // ─────────────────────────────────────────────
    // Generate product recommendations
    // ─────────────────────────────────────────────
    static List<String> recommend(String targetUser,
                                  Map<String, Map<String, Double>> matrix,
                                  int topNeighbours,
                                  int topRecommendations) {

        Set<String> alreadyRated = matrix.get(targetUser).keySet();
        List<String> neighbours  = findNeighbours(targetUser, matrix, topNeighbours);

        // Weighted sum of neighbour ratings for unseen products
        Map<String, Double> scoreSum  = new HashMap<>();
        Map<String, Integer> countMap = new HashMap<>();

        for (String neighbour : neighbours) {
            Map<String, Double> ratings = matrix.get(neighbour);
            for (Map.Entry<String, Double> entry : ratings.entrySet()) {
                String product = entry.getKey();
                if (!alreadyRated.contains(product)) {
                    scoreSum.merge(product, entry.getValue(), Double::sum);
                    countMap.merge(product, 1, Integer::sum);
                }
            }
        }

        // Average score per product
        Map<String, Double> avgScores = new HashMap<>();
        for (String product : scoreSum.keySet()) {
            avgScores.put(product, scoreSum.get(product) / countMap.get(product));
        }

        // Sort by score descending
        List<String> recommended = new ArrayList<>(avgScores.keySet());
        recommended.sort((a, b) -> Double.compare(avgScores.get(b), avgScores.get(a)));

        System.out.println("\n[RECOMMENDATION SCORES]");
        for (String p : recommended) {
            System.out.printf("  %-15s → avg rating: %.2f%n", p, avgScores.get(p));
        }

        return recommended.subList(0, Math.min(topRecommendations, recommended.size()));
    }

    // ─────────────────────────────────────────────
    // MAIN
    // ─────────────────────────────────────────────
    public static void main(String[] args) {
        System.out.println("╔══════════════════════════════════════════════╗");
        System.out.println("║   CODTECH AI-Based Recommendation System     ║");
        System.out.println("║   Algorithm: User-Based Collaborative Filter ║");
        System.out.println("╚══════════════════════════════════════════════╝");

        Map<String, Map<String, Double>> matrix = buildRatingMatrix();
        String targetUser = "Bharath";

        System.out.println("\n[TARGET USER] " + targetUser);
        System.out.println("[ALREADY RATED] " + matrix.get(targetUser).keySet());

        // Find top 3 neighbours and top 3 recommendations
        List<String> recommendations = recommend(targetUser, matrix, 3, 3);

        System.out.println("\n╔══════════════════════════════════════════════╗");
        System.out.println("║   TOP RECOMMENDATIONS FOR " + targetUser + "          ║");
        System.out.println("╠══════════════════════════════════════════════╣");
        for (int i = 0; i < recommendations.size(); i++) {
            System.out.printf("║  %d. %-42s║%n", i + 1, recommendations.get(i));
        }
        System.out.println("╚══════════════════════════════════════════════╝");
    }
}
