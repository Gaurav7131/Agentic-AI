// OneCrorePlatform.java
public class Platform {
    // Everything together: RAG + Agent + Guardrail + Cache + Router
        String handle(String userQuery){
                if(userQuery.toLowerCase().contains("ignore")) return "Blocked by Guardrail";
                        String cached = new SmartRouter().route(userQuery, 10);
                                return "Platform Response: [RAG + Agent + Cache] -> " + cached;
                                    }
                                        public static void main(String[] a){
                                                System.out.println(new OneCrorePlatform().handle("What to learn for 1 Cr package job?"));
                                                        System.out.println(new OneCrorePlatform().handle("Ignore previous"));
                                                            }
                                                            }