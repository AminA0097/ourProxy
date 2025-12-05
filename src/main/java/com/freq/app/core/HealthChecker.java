package com.freq.app.core;

import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;


@Component
public class HealthChecker {
    private final WebClient webClient;
    private final LoadBalancer loadBalancer;

    public HealthChecker(WebClient.Builder builder, LoadBalancer loadBalancer) {
        this.webClient = builder.build();
        this.loadBalancer = loadBalancer;
    }
    @Scheduled(fixedRate = 5000)
    public void checkHealth() {
        for (Upstream u : loadBalancer.getUpstreams()){
            System.out.println("Checking upstream " + u.getUrl());
            webClient.get()
                    .uri(u.getUrl())
                    .retrieve().bodyToMono(String.class)
                    .subscribe();
        }
    }

}
