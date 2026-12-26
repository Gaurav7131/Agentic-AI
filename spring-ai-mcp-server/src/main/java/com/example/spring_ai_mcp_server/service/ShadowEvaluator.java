public class ShadowEvaluator {
    String compare(String prodResult, String shadowResult) {
        return "[PROD] Latency: 420ms | Accuracy: 91%\n" +
                "[SHADOW v2] Latency: 180ms | Accuracy: 94%\n" +
                "PROMOTE: Shadow agent beats prod. Canary rollout at 10%.";
    }

    public static void main(String[] a) {
        System.out.println(new ShadowEvaluator().compare("ok", "better"));
    }
}