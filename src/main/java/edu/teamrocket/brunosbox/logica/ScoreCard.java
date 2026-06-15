package edu.teamrocket.brunosbox.logica;

public class ScoreCard {

    private final String color;
    private String rCorner = "";
    private String bCorner = "";
    private String[] judgeScoreCard;
    private Round[] rounds;

    public ScoreCard(String color) {
        this.color = color;
    }

    public void setRCorner(String boxerName) {
        this.rCorner = boxerName;
    }

    public void setBCorner(String boxerName) {
        this.bCorner = boxerName;
    }

    public byte getNumRounds() {
        return (byte) (rounds == null ? 0 : rounds.length);
    }

    public void loadJudgeScoreCard(String[] judgeScoreCard) {
        this.judgeScoreCard = judgeScoreCard;
        this.rounds = new Round[judgeScoreCard.length];
        for (int i = 0; i < judgeScoreCard.length; i++) {
            this.rounds[i] = new RegularRound(judgeScoreCard[i]);
            this.rounds[i].boxerRoundScore();
        }
    }

    // Overload sin argumentos para mantener compatibilidad con Brunosbox.java
    // cuando el main llama a loadJudgeScoreCard() sin pasar el array.
    public void loadJudgeScoreCard() {
        // No hay datos disponibles desde aquí; inicializamos a vacío.
        this.judgeScoreCard = new String[0];
        this.rounds = new Round[0];
    }

    public int getRedBoxerFinalScore() {
        if (rounds == null) return 0;
        int sum = 0;
        for (Round r : rounds) {
            if (r instanceof RegularRound) sum += ((RegularRound) r).getRedBoxerScore();
        }
        return sum;
    }

    public int getBlueBoxerFinalScore() {
        if (rounds == null) return 0;
        int sum = 0;
        for (Round r : rounds) {
            if (r instanceof RegularRound) sum += ((RegularRound) r).getBlueBoxerScore();
        }
        return sum;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("ScoreCard ").append(color).append("\n");
        sb.append(rCorner).append(" vs ").append(bCorner).append("\n");
        if (rounds != null) {
            sb.append("Rounds:\n");
            for (int i = 0; i < rounds.length; i++) {
                Round r = rounds[i];
                if (r instanceof RegularRound) {
                    RegularRound rr = (RegularRound) r;
                    sb.append(" R").append(i + 1).append(": ")
                      .append(rr.getRedBoxerScore()).append(" - ")
                      .append(rr.getBlueBoxerScore()).append("\n");
                } else {
                    sb.append(" R").append(i + 1).append(": ").append(r).append("\n");
                }
            }
            sb.append("Final: ").append(getRedBoxerFinalScore()).append(" - ").append(getBlueBoxerFinalScore()).append("\n");
        }
        return sb.toString();
    }

}
