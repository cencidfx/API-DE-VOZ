package dio.budgeting.application;

import dio.budgeting.application.input.ExpenseRequest;
import dio.budgeting.application.output.TransactionResponse;
import dio.budgeting.domain.FinancialTransaction;
import dio.budgeting.domain.TransactionRepository;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.stereotype.Component;

@Component
public class CreateExpenseService {

    private final TransactionRepository transactionGateway;

    public CreateExpenseService(TransactionRepository transactionGateway) {
        this.transactionGateway = transactionGateway;
    }

    @Tool(
            name = "create-expense-record",
            description = "Cria e armazena uma nova despesa financeira"
    )
    public TransactionResponse save(ExpenseRequest request) {

        FinancialTransaction expense = new FinancialTransaction(
                request.description(),
                request.amount(),
                request.category()
        );

        FinancialTransaction storedExpense =
                transactionGateway.save(expense);

        return TransactionResponse.from(storedExpense);
    }
}