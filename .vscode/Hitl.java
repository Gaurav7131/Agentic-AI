// HumanInLoop.java
public class HumanInLoop {
    String decide(String action, int risk){
            if(risk > 80) return "HIGH RISK: " + action + " -> STOPPED. Waiting for Human Approval";
                    if(risk > 40) return "MEDIUM RISK: " + action + " -> Auto-done + Human Notified";
                            return "LOW RISK: " + action + " -> Auto-approved by Agent";
                                }
                                    public static void main(String[] a){
                                            HumanInLoop h = new HumanInLoop();
                                                    System.out.println(h.decide("Send Email", 10));
                                                            System.out.println(h.decide("Refund Rs 50000", 95));
                                                                }
                                                                }