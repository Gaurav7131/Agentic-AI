// ConstitutionalShield.java
public class ConstitutionalShield {
    String inspect(String output) {
        if (output.contains("guarantee") || output.contains("bypass")) {
            return "BLOCKED: Policy violation detected. Re-routing to safe fallback.";
        }
        return "PASSED: Output aligned with company constitution & RBI/DPDP rules.";
    }

    public static void main(String[] a) {
        System.out.println(new ConstitutionalShield().inspect("We guarantee 100% loan approval"));
    }
}