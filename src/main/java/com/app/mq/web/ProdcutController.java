package com.app.mq.web;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/product")
public class ProdcutController {

    @GetMapping
    public String testProduct(){
        return "testProduct";
    }

}
