package com.tubes.picturesharing;

import lombok.*;

import java.util.List;

@Getter
@AllArgsConstructor
public class PageResult<T> {
    private List<T> content;
    private int currentPage;
    private int totalPages;
    private int totalItems;
    private int limit;
    private int offset;

    public static <T> PageResult<T> of(int page, int limit, int totalItems) {
        limit = Math.max(1, limit);
        int totalPages = Math.max(1, (int) Math.ceil((double) totalItems / limit));
        int currentPage = Math.clamp(page, 1, totalPages);
        int offset = (currentPage - 1) * limit;

        return new PageResult<>(List.of(), currentPage, totalPages, totalItems, limit, offset);
    }

    public PageResult<T> withContent(List<T> content) {
        return new PageResult<>(content, currentPage, totalPages, totalItems, limit, offset);
    }

    public boolean hasPrevious() {
        return currentPage > 1;
    }
    public boolean hasNext() {
        return currentPage < totalPages;
    }
}
