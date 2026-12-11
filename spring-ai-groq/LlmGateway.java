// LlmGateway.java
public class LlmGateway {
    String route(String provider, String q){
            if(provider.equals("openai")) return "[OpenAI GPT-4] " + q + " -> Answer";
                    if(provider.equals("gemini")) return "[Gemini Pro] " + q + " -> Answer";
                            if(provider.equals("local")) return "[Local Llama] " + q + " -> Answer";
                                    return "No Provider";
                                        }
                                            public static void main(String[] a){
                                                    LlmGateway g = new LlmGateway();
                                                            System.out.println(g.route("openai", "Jio plan?"));
                                                                    System.out.println(g.route("local", "Jio plan?"));
                                                                        }
                                                                        }