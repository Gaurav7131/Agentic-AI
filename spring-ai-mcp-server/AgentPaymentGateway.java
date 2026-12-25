// AgentPaymentGateway.java
public class AgentPaymentGateway {
    String settle(String buyerAgent, String sellerAgent, double amount) {
            return "[ESCROW] Locked ₹" + amount + " from " + buyerAgent + "\n" +
                           "[VERIFY] SLA met by " + sellerAgent + "\n" +
                                          "[SETTLE] Instant UPI/API payout done.\n" +
                                                         "Zero invoices. Agents paying agents automatically.";
                                                             }
                                                                 public static void main(String[] a) {
                                                                         System.out.println(new AgentPaymentGateway().settle("AdAgent", "DataScraperAgent", 4.50));
                                                                             }
                                                                             }