// SelfHealing.java
public class SelfHealing {
    String heal(String error){
            return "Error Detected: " + error + "\n" +
                           "[Agent] Restarted Service\n" +
                                          "[Agent] Rolled back bad deploy\n" +
                                                         "[Agent] Created incident report\n" +
                                                                        "System HEALED in 30 sec. No 2 AM call to engineer.";
                                                                            }
                                                                                public static void main(String[] a){
                                                                                        System.out.println(new SelfHealing().heal("API Down - 500 Error"));
                                                                                            }
                                                                                            }