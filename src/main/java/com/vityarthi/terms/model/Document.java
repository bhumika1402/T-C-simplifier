package com.vityarthi.terms.model;

public class Document {
    private long id;
    private String title;
    private String originalText;
    private String simplifiedText;
    private String summaryText;
    private Double avgRiskScore;

    public long getId() { return id; }
    public void setId(long id) { this.id = id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getOriginalText() { return originalText; }
    public void setOriginalText(String originalText) { this.originalText = originalText; }

    public String getSimplifiedText() { return simplifiedText; }
    public void setSimplifiedText(String simplifiedText) { this.simplifiedText = simplifiedText; }

    public String getSummaryText() { return summaryText; }
    public void setSummaryText(String summaryText) { this.summaryText = summaryText; }

    public Double getAvgRiskScore() { return avgRiskScore; }
    public void setAvgRiskScore(Double avgRiskScore) { this.avgRiskScore = avgRiskScore; }
}
