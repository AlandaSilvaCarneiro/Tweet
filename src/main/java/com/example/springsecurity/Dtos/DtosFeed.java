package com.example.springsecurity.Dtos;

import java.util.List;

public record DtosFeed(
        List<ItensFeedDtos> feedItens,
        int page,
        int pagesize,
        int totalpage,
        Long totalElements
) {
}
