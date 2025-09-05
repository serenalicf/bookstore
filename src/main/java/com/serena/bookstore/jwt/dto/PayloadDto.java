package com.serena.bookstore.jwt.dto;

import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.util.List;

@Data
@EqualsAndHashCode
@Builder
public class PayloadDto {
    private String sub;
    private Long iat; //issue time
    private Long exp;
    private String jti; //jwt id
    private String username;
    private List<String> authorities;
}
