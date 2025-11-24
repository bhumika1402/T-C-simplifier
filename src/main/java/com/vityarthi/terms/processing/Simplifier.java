package com.vityarthi.terms.processing;

import java.util.*;
import java.util.stream.Collectors;

/**
 * Very small rule-based simplifier for demo.
 */
public class Simplifier {
    private static final Map<String, String> DICT = Map.ofEntries(
            Map.entry("hereinafter", "from now on"),
            Map.entry("notwithstanding the foregoing", "despite that"),
            Map.entry("without limitation", "including"),
            Map.entry("prior to", "before")
    );

    public String simplify(String text) {
        // naive: split into sentences by period, question, or exclamation
        String[] sentences = text.split("(?<=[.?!])\\s+");
        StringBuilder sb = new StringBuilder();
        for (String s : sentences) {
            String s1 = normalize(s);
            s1 = replaceDict(s1);
            s1 = breakLongSentence(s1);
            sb.append(s1.trim());
            if (!s1.endsWith(".")) sb.append('.');
            sb.append('\n');
        }
        return sb.toString();
    }

    private String normalize(String s) {
        return s.replaceAll("\\s+", " ").trim();
    }

    private String replaceDict(String s) {
        String out = s;
        for (var e : DICT.entrySet()) {
            out = out.replaceAll("(?i)" + java.util.regex.Pattern.quote(e.getKey()), e.getValue());
        }
        return out;
    }

    private String breakLongSentence(String s) {
        if (s.length() <= 150) return s;
        // break at commas or semicolons
        return Arrays.stream(s.split("[,;]"))
                .map(String::trim)
                .collect(Collectors.joining(". "));
    }

    public String generateSummary(String originalText, List<ClauseDetector.ClauseFlag> flags) {
        if (flags != null && !flags.isEmpty()) {
            Map<String, Long> counts = flags.stream().collect(Collectors.groupingBy(ClauseDetector.ClauseFlag::getType, Collectors.counting()));
            StringBuilder sb = new StringBuilder();
            sb.append("Detected clause types and counts:\n");
            counts.forEach((k,v) -> sb.append(String.format("- %s: %d\n", k, v)));
            return sb.toString();
        } else {
            // fallback: first 5 simplified sentences
            String[] s = simplify(originalText).split("\\r?\\n");
            StringBuilder sb = new StringBuilder();
            for (int i=0;i<Math.min(5,s.length);i++) sb.append("- ").append(s[i].trim()).append("\n");
            return sb.toString();
        }
    }
}
