// SmartRouter.java
public class SmartRouter {
    String route(String q, int budget){
            if(budget < 5) return "[Local SLM - Free] " + q + " -> Jio 349";
                    if(q.length() < 30) return "[Gemini Flash - Rs 0.01] Fast Answer";
                            return "[GPT-4 - Rs 0.10] Deep Answer";
                                }
                                    public static void main(String[] a){
                                            SmartRouter s = new SmartRouter();
                                                    System.out.println(s.route("Jio plan?", 2));
                                                            System.out.println(s.route("Explain full Jio vs Airtel business model in detail", 100));
                                                                }
                                                                }