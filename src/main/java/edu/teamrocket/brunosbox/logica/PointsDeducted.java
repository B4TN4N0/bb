package edu.teamrocket.brunosbox.logica;

/**
 * Minimal PointsDeducted implementation: parse score string and ignore
 * deduction detail for now (keeps core integer scores). This is
 * sufficient for compilation and basic behavior.
 */
public class PointsDeducted extends RegularRound {

    public PointsDeducted(String rawScore) {
        super(rawScore);
    }

}
