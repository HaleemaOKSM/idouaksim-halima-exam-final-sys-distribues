package halima.idouaksim.chatbotservice.agent;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.MessageChatMemoryAdvisor;
import org.springframework.ai.chat.memory.ChatMemory;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.ai.tool.ToolCallbackProvider;
import org.springframework.stereotype.Service;

@Service
public class EbankAIAgent {

    private final ChatClient chatClient;

    public EbankAIAgent(
            ChatClient.Builder chatClient,
            ChatMemory chatMemory,
            ToolCallbackProvider tools
    ) {
        this.chatClient = chatClient
                .defaultSystem("""
                    Vous êtes un assistant bancaire intelligent.
                    Vous répondez aux questions concernant
                    les bénéficiaires et les virements bancaires.

                    Utilisez les outils MCP pour consulter les données.
                    N'inventez aucune information.
                    Si aucun contexte n'est disponible,
                    répondez : JE NE SAIS PAS.

                    Vous pouvez uniquement consulter les données.
                    Répondez en français.
                    """)

                .defaultAdvisors(
                        MessageChatMemoryAdvisor
                                .builder(chatMemory)
                                .build()
                )

                .defaultAdvisors(a ->
                        a.param(ChatMemory.CONVERSATION_ID, "default")
                )

                .defaultToolCallbacks(tools.getToolCallbacks())

                .build();
    }

    public String chat(Prompt prompt) {
        return chatClient.prompt(prompt)
                .call()
                .content();
    }
}