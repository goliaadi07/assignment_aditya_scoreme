public ValidationResult validate(Document doc) {
    try {
        if (doc == null) {
            // FIX: Using proper validation exception
            throw new IllegalArgumentException("Document is null");
        }

        String content = doc.extractContent();

        if (content == null || content.isEmpty()) {
            // FIX: Avoiding generic exception
            throw new IllegalArgumentException("Empty content");
        }

        return runValidationRules(content);

    } catch (IllegalArgumentException e) {
        // FIX: Expected validation error ; avoiding stacktrace flooding
        System.err.println("Validation failed: " + e.getMessage());

        // FIX: Avoiding returning null
        return new ValidationResult(false, e.getMessage());

    } catch (Exception e) {
        // FIX: Unexpected errors ; log + rethrow
        e.printStackTrace();
        throw e;
    }
}

public void validateBatch(List<Document> docs) {
    for (Document doc : docs) {
        try {
            ValidationResult r = validate(doc);

            // FIX: Null-safe check
            if (r != null && r.isValid()) {
                saveResult(r);
            }

        } catch (Exception e) {
            // FIX: Do not swallow exception
            e.printStackTrace();
        }
    }
}