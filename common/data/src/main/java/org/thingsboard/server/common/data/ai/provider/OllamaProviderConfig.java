package org.thingsboard.server.common.data.ai.provider;

import jakarta.validation.constraints.NotNull;

public record OllamaProviderConfig(
        @NotNull String baseUrl
) implements AiProviderConfig {}