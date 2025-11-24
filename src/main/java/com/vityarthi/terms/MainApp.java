package com.vityarthi.terms;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

import com.vityarthi.terms.model.Document;
import com.vityarthi.terms.service.DocumentService;

public class MainApp {
    public static void main(String[] args) throws Exception {
        System.out.println("Terms & Conditions Simplifier - Demo\n");
        if (args.length < 1) {
            System.out.println("Usage: java -cp <jar> com.vityarthi.terms.MainApp <path-to-txt-file>");
            return;
        }
        Path p = Path.of(args[0]);
        if (!Files.exists(p)) {
            System.err.println("File not found: " + p);
            return;
        }
        String text = Files.readString(p);
        DBUtil.initDatabase(); // create tables and H2 DB
        DocumentService service = new DocumentService();
        long docId = service.saveNewDocument("Sample T&C", text);
        System.out.println("Saved document with id=" + docId);
        ExecutorService exec = Executors.newFixedThreadPool(2);
        exec.submit(() -> {
            try {
                service.processDocument(docId);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }).get(); // wait for completion for demo
        exec.shutdown();
        // Fetch and display summary
        Document d = service.getDocument(docId);
        System.out.println("--- Summary ---");
        System.out.println(d.getSummaryText());
        System.out.println("--- Simplified (first 800 chars) ---\n" + 
                           (d.getSimplifiedText().length() > 800 ? d.getSimplifiedText().substring(0,800) + "..." : d.getSimplifiedText()));
    }
}
