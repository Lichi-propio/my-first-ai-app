package cgi.es.myfirstaiapp.config;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.model.ToolContext;
import org.springframework.ai.ollama.OllamaChatModel;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Description;
import java.util.function.Function;

@Configuration
public class AiAgentConfig {

    @Bean
    public ChatClient chatClient(ChatClient.Builder builder, OllamaChatModel chatModel) {
        return builder
                .defaultTools(new MyTools())
                .build();
    }

    public static class MyTools {
        @Tool(description = "Obtiene la hora actual del sistema")
        public String getCurrentTimeTool() {
            return java.time.LocalDateTime.now().toString();
        }
    }

    @Bean
    @Description("Obtiene la hora actual del sistema")
    public Function<TimeRequest, TimeResponse> getCurrentTime() {
        return request -> new TimeResponse(java.time.LocalDateTime.now().toString());
    }

    public record TimeRequest(String message) {}
    public record TimeResponse(String time) {}
}
