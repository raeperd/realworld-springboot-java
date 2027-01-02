package io.github.raeperd.realworld.application;

import org.springframework.context.annotation.Configuration;
import org.springframework.core.Ordered;
import org.springframework.core.annotation.Order;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.web.method.support.HandlerMethodArgumentResolver;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

import java.util.List;

// Takes precedence over the Pageable resolver registered by Spring Data
@Order(Ordered.HIGHEST_PRECEDENCE)
@Configuration
class WebMvcConfiguration implements WebMvcConfigurer {

    private static final int DEFAULT_LIMIT = 20;

    @Override
    public void addArgumentResolvers(List<HandlerMethodArgumentResolver> resolvers) {
        final var resolver = new OffsetPageableArgumentResolver();
        resolver.setSizeParameterName("limit");
        resolver.setPageParameterName("offset");
        resolver.setFallbackPageable(PageRequest.of(0, DEFAULT_LIMIT, Sort.by("createdAt").descending()));
        resolvers.add(resolver);
    }
}
