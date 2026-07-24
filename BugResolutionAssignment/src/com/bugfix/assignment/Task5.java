package com.bugfix.assignment;

import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Task5 {

    private static final Logger logger =
            LoggerFactory.getLogger(Task5.class);

    public ValidationResult validate(Document doc) {
        try {
            if (doc == null) {
                // FIX: Use IllegalArgumentException for expected validation failures.
                throw new IllegalArgumentException("Document is null");
            }

            String content = doc.extractContent();

            if (content == null || content.isEmpty()) {
                // FIX: Use IllegalArgumentException for expected validation failures.
                throw new IllegalArgumentException("Empty content");
            }

            return runValidationRules(content);

        } catch (IllegalArgumentException e) {
            // FIX: Log expected validation failures without stack trace.
            logger.warn("Validation failed: {}", e.getMessage());

            // FIX: Replace with your project's invalid ValidationResult.
            return null;

        } catch (Exception e) {
            // FIX: Log unexpected runtime errors with stack trace.
            logger.error("Unexpected error during validation", e);

            // FIX: Replace with your project's invalid ValidationResult.
            return null;
        }
    }

    public void validateBatch(List<Document> docs) {
        for (Document doc : docs) {
            try {
                ValidationResult r = validate(doc);

                // FIX: Prevent NullPointerException.
                if (r != null && r.isValid()) {
                    saveResult(r);
                }

            } catch (Exception e) {
                // FIX: Log the exception instead of silently swallowing it.
                logger.error("Error while validating document", e);
            }
        }
    }
}