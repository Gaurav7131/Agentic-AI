// PromptVersioning.java
import java.util.*;

public class PromptVersioning {
    Map<String, String> prompts = Map.of("v1", "Tell Jio plan", "v2", "You are Jio expert, give plan in JSON");

        String eval(String promptVersion, String output) {
                int score = output.contains("349") ? 100 : 0;
                        return promptVersion + " Score: " + score;
                            }

                                public static void main(String[] a) {
                                        PromptVersioning p = new PromptVersioning();
                                                System.out.println(p.eval("v1", "Jio 349 is best"));
                                                        System.out.println(p.eval("v2", "Jio plan is good")); // Fail
                                                            }
                                                            }