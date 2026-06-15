package edu.teamrocket.brunosbox.logica;

public class RoundFactory {

    public static Round getRound(String rawScore) {
        if (rawScore == null) return new RegularRound("");
        String s = rawScore.trim();
        // Simple heuristics
        if (s.contains(",")) {
            return new PointsDeducted(s);
        }
        if (s.contains("8")) {
            // treat as knockdown if one side has 8
            return new KnockdownRound(s);
        }
        return new RegularRound(s);
    }

}
