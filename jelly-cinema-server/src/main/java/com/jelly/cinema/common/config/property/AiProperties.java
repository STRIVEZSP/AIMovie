package com.jelly.cinema.common.config.property;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

import java.util.List;

@Data
@Component
@ConfigurationProperties(prefix = "ai")
public class AiProperties {
    private boolean enable;
    private String key;
    private List<Provider> providers;
    private Failover failover;
    private Cache cache = new Cache();
    private RateLimit rateLimit = new RateLimit();

    @Data
    public static class Provider {
        private String name;
        private Integer priority;
        private boolean enabled;
        private String apiKey;
        private String baseUrl;
        private String model;
        private Double temperature;
        private Integer maxTokens;
        private Integer timeout;
    }

    @Data
    public static class Failover {
        private Integer failureThreshold;
        private Integer timeout;
        private Integer healthCheckInterval;
        private Integer retryCount;
        private Integer retryInterval;
    }

    @Data
    public static class Cache {
        private boolean enable = true;
        private Long defaultTtlSeconds = 1800L;
        private Long summaryTtlSeconds = 21600L;
        private Long searchTtlSeconds = 900L;
    }

    @Data
    public static class RateLimit {
        private boolean enable = true;
        private Integer perMinute = 30;
    }
}
