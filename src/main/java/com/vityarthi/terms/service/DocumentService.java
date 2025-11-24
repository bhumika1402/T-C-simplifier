package com.vityarthi.terms.service;

import com.vityarthi.terms.dao.DocumentDAO;
import com.vityarthi.terms.model.Document;
import com.vityarthi.terms.processing.ClauseDetector;
import com.vityarthi.terms.processing.RiskScorer;
import com.vityarthi.terms.processing.Simplifier;

import java.util.List;

public class DocumentService {
    private final DocumentDAO dao = new DocumentDAO();
    private final Simplifier simplifier = new Simplifier();
    private final ClauseDetector detector = new ClauseDetector();
    private final RiskScorer scorer = new RiskScorer();

    public long saveNewDocument(String title, String originalText) throws Exception {
        Document d = new Document();
        d.setTitle(title);
        d.setOriginalText(originalText);
        return dao.insert(d);
    }

    public void processDocument(long docId) throws Exception {
        Document d = dao.findById(docId);
        if (d == null) throw new IllegalArgumentException("Document not found: " + docId);
        // Simplify
        String simplified = simplifier.simplify(d.getOriginalText());
        d.setSimplifiedText(simplified);
        // Detect clauses
        List<ClauseDetector.ClauseFlag> flags = detector.detectClauses(d.getOriginalText());
        double avg = scorer.computeAverage(flags);
        d.setAvgRiskScore(avg);
        // Summary: top 5 flagged clause types or first 5 sentences simplified
        String summary = simplifier.generateSummary(d.getOriginalText(), flags);
        d.setSummaryText(summary);
        dao.updateProcessed(d);
        // persist clause flags (omitted for brevity) -> could be added similarly using a ClauseFlagDAO
    }

    public Document getDocument(long docId) throws Exception {
        return dao.findById(docId);
    }
}
