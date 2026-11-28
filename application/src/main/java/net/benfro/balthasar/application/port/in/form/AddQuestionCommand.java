package net.benfro.balthasar.application.port.in.form;

import lombok.Builder;
import net.benfro.balthasar.domain.model.QuestionCategory;

import java.util.List;

@Builder
public record AddQuestionCommand(String text, QuestionCategory category, List<String> optionLabels) {

    public AddQuestionCommand {
        optionLabels = optionLabels == null ? List.of() : List.copyOf(optionLabels);
    }
}
