// CostOptimizer.java
import java.util.*;

public class CostOptimizer {
    Map<String, String> cache = new HashMap<>();

        String ask(String query) {
                if (cache.containsKey(query)) return "[Cache Hit - Rs 0] " + cache.get(query);
                        String answer;
                                if (query.length() < 20) {
                                            answer = "[Small Model - Rs 0.01] Jio 349";
                                                    } else {
                                                                answer = "[Big Model - Rs 0.10] Detailed Jio Analysis";
                                                                        }
                                                                                cache.put(query, answer);
                                                                                        return answer;
                                                                                            }
                                                                                                public static void main(String[] a) {
                                                                                                        CostOptimizer c = new CostOptimizer();
                                                                                                                System.out.println(c.ask("Jio plan?"));
                                                                                                                        System.out.println(c.ask("Jio plan?")); // Cache hit
                                                                                                                            }
                                                                                                                            }