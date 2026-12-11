// DistributedRag.java
import java.util.*;
import java.util.concurrent.*;

public class DistributedRag {
    // In a 1 Cr company, there is not 1 Vector DB, there are 10 shards
        List<String> shardSearch(String shard, String q) throws Exception {
                Thread.sleep(50);
                        return List.of(shard + ": Jio 349 found");
                            }

                                String parallelSearch(String query) throws Exception {
                                        ExecutorService ex = Executors.newFixedThreadPool(3);
                                                List<Future<List<String>>> futures = List.of(
                                                            ex.submit(() -> shardSearch("Shard-1", query)),
                                                                        ex.submit(() -> shardSearch("Shard-2", query)),
                                                                                    ex.submit(() -> shardSearch("Shard-3", query))
                                                                                            );
                                                                                                    StringBuilder out = new StringBuilder();
                                                                                                            for (var f : futures) out.append(f.get()).append("\n");
                                                                                                                    ex.shutdown();
                                                                                                                            return out.toString();
                                                                                                                                }
                                                                                                                                    public static void main(String[] a) throws Exception {
                                                                                                                                            System.out.println(new DistributedRag().parallelSearch("Jio plan"));
                                                                                                                                                }
                                                                                                                                                }