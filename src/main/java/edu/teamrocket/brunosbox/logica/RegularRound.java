package edu.teamrocket.brunosbox.logica;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class RegularRound implements Round {

    private final String rawScore;
    private int redBoxerScore;
    private int blueBoxerScore;

    public RegularRound(String rawScore) {
        this.rawScore = rawScore == null ? "" : rawScore.trim();
    }

    @Override
    public void boxerRoundScore() {
        if (rawScore.contains("-")) {
            String[] parts = rawScore.split("-", 2);
            String left = parts[0];
            String right = parts.length > 1 ? parts[1] : "";
            Integer l = lastInt(left);
            Integer r = firstInt(right);
            if (l != null && r != null) {
                this.redBoxerScore = l;
                this.blueBoxerScore = r;
                return;
            }
        }
        int[] found = firstTwoInts(rawScore);
        if (found[0] != -1 && found[1] != -1) {
            this.redBoxerScore = found[0];
            this.blueBoxerScore = found[1];
        } else if (found[0] != -1) {
            this.redBoxerScore = found[0];
            this.blueBoxerScore = 0;
        } else {
            this.redBoxerScore = 0;
            this.blueBoxerScore = 0;
        }
    }

    private Integer lastInt(String s) {
        Pattern p = Pattern.compile("(\\d+)(?!.*\\d)");
        Matcher m = p.matcher(s);
        if (m.find()) return Integer.valueOf(m.group(1));
        return null;
    }

    private Integer firstInt(String s) {
        Pattern p = Pattern.compile("(\\d+)");
        Matcher m = p.matcher(s);
        if (m.find()) return Integer.valueOf(m.group(1));
        return null;
    }

    private int[] firstTwoInts(String s) {
        int[] res = new int[]{-1, -1};
        Pattern p = Pattern.compile("(\\d+)");
        Matcher m = p.matcher(s);
        int idx = 0;
        while (m.find() && idx < 2) {
            res[idx++] = Integer.parseInt(m.group(1));
        }
        return res;
    }

    public int getRedBoxerScore() {
        return redBoxerScore;
    }

    public int getBlueBoxerScore() {
        return blueBoxerScore;
    }

    @Override
    public String toString() {
        return redBoxerScore + " - " + blueBoxerScore;
    }

}
