package com.serena.bookstore.controller;

import com.serena.bookstore.core.BaseResult;
import com.serena.bookstore.core.DataResult;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/resource")
public class ResourceController {

    @GetMapping
    public ResponseEntity<BaseResult> resource() {
        DataResult<String> result = new DataResult<>();
        result.setCode(HttpStatus.OK.value());
        result.setMsg("Success");
        result.setData("Protected resource");
        return ResponseEntity.ok(result);
    }
}
