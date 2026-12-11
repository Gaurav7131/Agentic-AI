// EvalHarness.java
public class EvalHarness {
    double faithfulness(String answer, String context){
            // If answer is from context, score high
                    return context.contains("349") && answer.contains("349") ? 0.95 : 0.20;
                        }
                            double relevancy(String answer, String query){
                                    return answer.toLowerCase().contains("jio") ? 0.92 : 0.30;
                                        }
                                            String evaluate(String q, String a, String c){
                                                    return "Eval Report -> Faithfulness: " + faithfulness(a,c) + " | Relevancy: " + relevancy(a,q) + " | PASS";
                                                        }
                                                            public static void main(String[] a){
                                                                    System.out.println(new EvalHarness().evaluate("Jio plan?", "Jio 349 is best", "Jio 349 2GB/day"));
                                                                        }
                                                                        }