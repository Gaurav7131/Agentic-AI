// PromptABTest.java
public class PromptABTest {
    String test(String promptV1, String promptV2){
            // Real world: 50% users get V1, 50% get V2
                    double scoreV1 = 0.82; // User satisfaction
                            double scoreV2 = 0.94;
                                    return scoreV2 > scoreV1 ? "Winner: Prompt V2 -> Deploy to 100%" : "Winner: Prompt V1";
                                        }
                                            public static void main(String[] a){
                                                    System.out.println(new PromptABTest().test("Tell Jio plan", "You are expert, tell Jio plan with price + validity"));
                                                        }
                                                        }