// SelfCorrectingAgent.java
public class SelfCorrectingAgent {
    String run(String q){
            String attempt1 = "Jio 999 is best"; // Wrong
                    // Agent reflects
                            String reflection = "Reflection: Price is wrong, check again";
                                    String attempt2 = "Jio 349 is best, 2GB/day, 28 days"; // Correct
                                            return attempt1 + "\n" + reflection + "\nFinal: " + attempt2;
                                                }
                                                    public static void main(String[] a){
                                                            System.out.println(new SelfCorrectingAgent().run("Jio plan?"));
                                                                }
                                                                }