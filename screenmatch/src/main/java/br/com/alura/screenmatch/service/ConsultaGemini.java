package br.com.alura.screenmatch.service;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;

@Service
public class ConsultaGemini {

    private static ChatClient chatClient;

    public ConsultaGemini(ChatClient.Builder builder) {
        ConsultaGemini.chatClient = builder.build();
    }

    public static String obterTraducao(String texto) {
        if (chatClient == null) {
            throw new IllegalStateException("ConsultaGemini ainda não foi inicializada pelo Spring.");
        }

        String prompt = "Traduza para o português apenas o texto a seguir, sem comentários adicionais: " + texto;

        return chatClient.prompt()
                .user(prompt)
                .call()
                .content();
    }
}
