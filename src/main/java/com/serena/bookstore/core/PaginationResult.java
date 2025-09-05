package com.serena.bookstore.core;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class PaginationResult<T> extends BaseResult{
//    private Integer code;
//    private String msg;
    private T data;
    private Long total;
}
