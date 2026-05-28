package dio.budgeting;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.condition.EnabledIfEnvironmentVariable;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.openai.OpenAiChatModel;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.assertj.core.api.AssertionsForInterfaceTypes.assertThat;

@SpringBootTest
@EnabledIfEnvironmentVariable(
        named = "OPENAI_API_KEY",
        matches = ".+"
)
class ChatModelValidationTest {

    @Autowired
    private OpenAiChatModel aiModel;

    @Test
    void shouldReturnCorrectMathResult() {

        ChatClient assistant = ChatClient
                .builder(aiModel)
                .defaultSystem("""
                        Você é um assistente focado em resolver operações matemáticas.
                        Responda somente com números.
                        """)
                .build();

        String result = assistant
                .prompt("""
                        Calcule:
                        15 + 25 - 10
                        Informe apenas o resultado final.
                        """)
                .call()
                .content();

        assertThat(result).contains("30");

        System.out.println("Resposta gerada: " + result);
    }
}