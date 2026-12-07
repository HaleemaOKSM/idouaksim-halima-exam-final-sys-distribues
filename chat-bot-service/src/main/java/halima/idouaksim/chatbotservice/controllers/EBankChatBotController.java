package halima.idouaksim.chatbotservice.controllers;

import halima.idouaksim.chatbotservice.agent.EbankAIAgent;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

@RestController
public class EBankChatBotController {

    private final EbankAIAgent ebankAIAgent;

    public EBankChatBotController(EbankAIAgent ebankAIAgent) {
        this.ebankAIAgent = ebankAIAgent;
    }

    @GetMapping(
            value = "/chat",
            produces = MediaType.TEXT_PLAIN_VALUE
    )
    public String chat(
            @RequestParam(
                    name = "query",
                    defaultValue = "Bonjour"
            ) String query
    ) {
        return ebankAIAgent.chat(new Prompt(query));
    }
}