package br.com.marcosfreire.loja.config;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotEmpty;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.validation.annotation.Validated;
import java.util.List;

@Validated
@ConfigurationProperties(prefix = "store")
public record StoreProperties(@Valid Order order, @Valid Cors cors) {
    public record Order(@Min(1) @Max(100) int maxItems) {}
    public record Cors(@NotEmpty List<String> allowedOrigins) {}
}
