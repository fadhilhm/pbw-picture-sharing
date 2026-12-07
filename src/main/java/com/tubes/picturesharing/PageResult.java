package com.tubes.picturesharing;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;


@Data
@AllArgsConstructor
public class PageResult<T> {
    private final List<T> content;
    private int currentPage;
    private int totalPages;
    private int totalItems;

    public boolean hasPrevious() {
        return currentPage > 1;
    }
    public boolean hasNext() {
        return currentPage < totalPages;
    }
}
