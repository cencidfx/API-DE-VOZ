package dio.budgeting.application.input;

import dio.budgeting.domain.Category;
import org.springframework.ai.tool.annotation.ToolParam;

public record SaveExpenseInput(

        @ToolParam(description = "Descrição da despesa")
        String description,

        @ToolParam(description = "Valor da despesa em reais")
        Long amount,

        @ToolParam(description = "Categoria da despesa")
        Category category

) {

    public boolean isValidAmount() {
        return amount != null && amount > 0;
    }

    public boolean hasDescription() {
        return description != null && !description.isBlank();
    }
}