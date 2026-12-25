import java.util.*;

public class SwarmConsensus {
    String vote(List<String> votes) {
        long approve = votes.stream().filter(v -> v.equals("YES")).count();
        return approve > votes.size() / 2
                ? "CONSENSUS REACHED (" + approve + "/" + votes.size() + "): Action Executed."
                : "CONSENSUS FAILED: Action Rejected by Swarm.";
    }

    public static void main(String[] a) {
        System.out.println(new SwarmConsensus().vote(List.of("YES", "YES", "NO", "YES", "YES")));
    }
}