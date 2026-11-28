package net.benfro.balthasar.adapter.in.rest.form;

import java.time.Instant;
import java.util.List;

public record FormResponse(
        Long id,
        String title,
        String description,
        List<QuestionResponse> questions,
        Instant createdAt) {

    public record QuestionResponse(Long id, String text, String category, List<QuestionOptionResponse> options) {
    }

    public record QuestionOptionResponse(Long id, String label) {
    }
}
