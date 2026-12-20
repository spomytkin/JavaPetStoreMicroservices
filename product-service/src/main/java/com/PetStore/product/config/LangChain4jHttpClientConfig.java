package com.PetStore.product.config;

import dev.langchain4j.http.client.HttpClientBuilder;
import dev.langchain4j.http.client.jdk.JdkHttpClientBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Boot 4.2 workaround: langchain4j 1.25.0-beta35's autoconfigured
 * Spring RestClient http-client builder references
 * org.springframework.boot.http.client.ClientHttpRequestFactorySettings,
 * renamed to HttpClientSettings in Spring Boot 4.2, so product-service
 * fails at startup with NoClassDefFoundError. Supplying beans with the
 * autoconfig's names makes it back off (@ConditionalOnMissingBean) and
 * uses the JDK http client instead. Remove once langchain4j ships a
 * Boot 4.2-compatible release.
 */
@Configuration
public class LangChain4jHttpClientConfig {

    @Bean("openAiChatModelHttpClientBuilder")
    public HttpClientBuilder openAiChatModelHttpClientBuilder() {
        return new JdkHttpClientBuilder();
    }

    @Bean("openAiStreamingChatModelHttpClientBuilder")
    public HttpClientBuilder openAiStreamingChatModelHttpClientBuilder() {
        return new JdkHttpClientBuilder();
    }
}
