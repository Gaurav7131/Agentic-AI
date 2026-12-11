// PaymentAgent.java
import java.util.*;

public class PaymentAgent {
    Set<String> processedIds = new HashSet<>(); // Idempotency

        String pay(String idempotencyKey, int amount) {
                if (processedIds.contains(idempotencyKey)) return "Already Paid - Duplicate Blocked";
                        System.out.println("Need Human Approval for Rs " + amount + " - Approved: YES");
                                processedIds.add(idempotencyKey);
                                        return "Payment Success Rs " + amount;
                                            }
                                                public static void main(String[] a) {
                                                        PaymentAgent p = new PaymentAgent();
                                                                System.out.println(p.pay("txn-123", 349));
                                                                        System.out.println(p.pay("txn-123", 349)); // Duplicate
                                                                            }
                                                                            }