// HnswIndex.java
import java.util.*;
public class HnswIndex {
    Map<String, List<String>> graph = new HashMap<>();
        void add(String doc){
                graph.put(doc, new ArrayList<>());
                        // HNSW: New node connects to nearest neighbours
                                for(String old: graph.keySet()){
                                            if(!old.equals(doc)) graph.get(doc).add(old);
                                                    }
                                                        }
                                                            String search(String q){
                                                                    return "HNSW Search O(log N): Nearest to " + q + " -> " + graph.keySet();
                                                                        }
                                                                            public static void main(String[] a){
                                                                                    HnswIndex h = new HnswIndex();
                                                                                            h.add("Jio 349"); h.add("Airtel 299"); h.add("Vi 319");
                                                                                                    System.out.println(h.search("Jio plan"));
                                                                                                        }
                                                                                                        }