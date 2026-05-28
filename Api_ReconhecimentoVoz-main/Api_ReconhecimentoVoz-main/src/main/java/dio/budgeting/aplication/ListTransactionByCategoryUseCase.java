package dio.budgeting.application;

import dio.budgeting.application.output.FinancialTransactionOutput;
import dio.budgeting.domain.Category;
import dio.budgeting.domain.TransactionRepository;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SearchTransactionsByCategoryService {

    private final TransactionRepository repository;

    public SearchTransactionsByCategoryService(TransactionRepository repository) {
        this.repository = repository;
    }

    @Tool(
            name = "search-transactions-category",
            description = "Busca transações financeiras com base em uma categoria"
    )
    public List<FinancialTransactionOutput> execute(

            @ToolParam(description = "Categoria utilizada para filtrar as transações")
            Category category

    ) {

        return repository
                .findAllbyCategory(category)
                .stream()
                .map(FinancialTransactionOutput::from)
                .toList();
    }
}