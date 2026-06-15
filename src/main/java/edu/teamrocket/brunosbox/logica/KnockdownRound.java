package edu.teamrocket.brunosbox.logica;

/**
 * Minimal KnockdownRound: same parsing as RegularRound but provided
 * to satisfy Brunosbox usage. In a fuller implementation it would
 * enforce 10-8 style behavior.
 */
public class KnockdownRound extends RegularRound {

    public KnockdownRound(String rawScore) {
        super(rawScore);
    }

}
