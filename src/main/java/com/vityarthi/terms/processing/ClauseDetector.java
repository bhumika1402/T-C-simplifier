package com.vityarthi.terms.processing;

import java.util.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * Simple regex/keyword based clause detector.
 */
public class ClauseDetector {

    public static class ClauseFlag {
        private final String text;
        private final String type;
        private final int start;
        private final int end;
        private double severity;

        public ClauseFlag(String text, String type, int start, int end) {
            this.text = text;
            this.type = type;
            this.start = start;
            this.end = end;
        }
        public String getText() { return text; }
        public String getType() { return type; }
        public int getStart() { return start; }
        public int getEnd() { return end; }
        public double getSeverity() { return severity; }
        public void setSeverity(double s) { this.severity = s; }
    }

    private final Map<String, String[]> patterns = new LinkedHashMap<>();

    public ClauseDetector() {
        patterns.put("AUTO_RENEWAL", new String[]{"automatic renewal", "renew automatically", "renewal will"});
        patterns.put("ARBITRATION", new String[]{"arbitration", "dispute resolution", "governed by the laws"});
        patterns.put("DATA_SHARING", new String[]{"third party", "share.*data", "collect.*information"});
        patterns.put("LIABILITY_LIMIT", new String[]{"limit of liability", "limitation of liability", "not liable for"});
    }

    public List<ClauseFlag> detectClauses(String text) {
        List<ClauseFlag> out = new ArrayList<>();
        String tLower = text.toLowerCase();
        int length = tLower.length();
        for (var entry : patterns.entrySet()) {
            String type = entry.getKey();
            for (String pat : entry.getValue()) {
                Pattern p = Pattern.compile(pat, Pattern.CASE_INSENSITIVE);
                Matcher m = p.matcher(text);
                while (m.find()) {
                    int s = Math.max(0, m.start() - 40);
                    int e = Math.min(length, m.end() + 40);
                    String snippet = text.substring(s, e);
                    ClauseFlag cf = new ClauseFlag(snippet, type, s, e);
                    out.add(cf);
                }
            }
        }
        return out;
    }
}
