package com.freq.app.core;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

@Component
public class LoadBalancer {

    private final List<Upstream> upstreams;
    private final AtomicInteger counter = new AtomicInteger(0);

    public LoadBalancer(
            @Value("${gateway.upstreams[0]}") List<String> upstreamUrls
    ) {
        this.upstreams = upstreamUrls.stream()
                .map(Upstream::new)
                .toList();
        System.out.println(upstreamUrls);
    }

    public Upstream next() {
        List<Upstream> healthy =
                upstreams.stream()
                        .filter(Upstream::isHealth)
                        .toList();

        if (healthy.isEmpty()) {
            return null;
        }

        int index = Math.abs(counter.getAndIncrement() % healthy.size());
        return healthy.get(index);
    }

    public List<Upstream> getUpstreams() {
        return upstreams;
    }
}
