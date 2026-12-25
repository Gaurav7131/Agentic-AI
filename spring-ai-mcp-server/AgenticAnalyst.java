// AgenticAnalyst.java
public class AgenticAnalyst {
    String analyze(String q){
            return "Question: " + q + "\n" +
                           "[Agent] Wrote SQL -> Ran on DB -> Made Chart\n" +
                                          "[Agent] Insight: Jio 349 sales up 40% in Pune\n" +
                                                         "[Agent] Action: Suggest increase stock in Pimpri\n" +
                                                                        "Analyst job done in 10 seconds";
                                                                            }
                                                                                public static void main(String[] a){
                                                                                        System.out.println(new AgenticAnalyst().analyze("Why sales dropped?"));
                                                                                            }
                                                                                            }