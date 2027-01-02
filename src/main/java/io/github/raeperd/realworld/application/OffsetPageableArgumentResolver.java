package io.github.raeperd.realworld.application;

import org.springframework.core.MethodParameter;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableHandlerMethodArgumentResolver;
import org.springframework.web.bind.support.WebDataBinderFactory;
import org.springframework.web.context.request.NativeWebRequest;
import org.springframework.web.method.support.ModelAndViewContainer;

/**
 * Reads the page parameter as the number of elements to skip, instead of the number of pages.
 */
class OffsetPageableArgumentResolver extends PageableHandlerMethodArgumentResolver {

    @Override
    public Pageable resolveArgument(MethodParameter methodParameter, ModelAndViewContainer mavContainer,
                                    NativeWebRequest webRequest, WebDataBinderFactory binderFactory) {
        final var pageable = super.resolveArgument(methodParameter, mavContainer, webRequest, binderFactory);
        return new OffsetPageRequest(pageable.getPageNumber(), pageable.getPageSize(), pageable.getSort());
    }

    @SuppressWarnings("java:S2160")
    private static class OffsetPageRequest extends PageRequest {

        private final int offset;

        private OffsetPageRequest(int offset, int limit, Sort sort) {
            super(offset / limit, limit, sort);
            this.offset = offset;
        }

        @Override
        public long getOffset() {
            return offset;
        }
    }
}
