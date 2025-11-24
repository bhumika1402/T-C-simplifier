package com.vityarthi.terms.processing;

import java.util.List;

/**
 * Simple heuristic scorer for clause flags.
 */
public class RiskScorer {
    public double computeAverage(List<ClauseDetector.ClauseFlag> flags) {
        if (flags == null || flags.isEmpty()) return 0.0;
        double sum = 0.0;
        for (ClauseDetector.ClauseFlag f : flags) {
            double base = baseScore(f.getType());
            // small heuristic: longer snippet -> slightly higher severity
            double lenFactor = Math.min(1.0, (f.getText().length() - 20) / 200.0);
            double score = Math.min(1.0, base + 0.2 * lenFactor);
            f.setSeverity(score);
            sum += score;
        }
        return sum / flags.size();
    }

private double baseScore(String type) {
    switch (type) {
        case "AUTO_RENEWAL":
            return 0.6;
        case "ARBITRATION":
            return 0.7;
        case "DATA_SHARING":
            return 0.65;
        case "LIABILITY_LIMIT":
            return 0.6;
        default:
            return 0.5;
    }
}
}
