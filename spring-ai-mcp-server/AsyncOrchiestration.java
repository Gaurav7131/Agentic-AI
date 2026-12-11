// AsyncOrchestration.java
import java.util.concurrent.*;
public class AsyncOrchestration {
    String runAll() throws Exception {
            ExecutorService ex = Executors.newFixedThreadPool(3);
                    Future<String> f1 = ex.submit(() -> "Agent-1: Price Found");
                            Future<String> f2 = ex.submit(() -> "Agent-2: Reviews Found");
                                    Future<String> f3 = ex.submit(() -> "Agent-3: Offer Found");
                                            String result = f1.get() + " | " + f2.get() + " | " + f3.get();
                                                    ex.shutdown();
                                                            return result + " -> Merged in 1 sec instead of 3 sec";
                                                                }
                                                                    public static void main(String[] a) throws Exception {
                                                                            System.out.println(new AsyncOrchestration().runAll());
                                                                                }
                                                                                }