package com.yonsai.batch.controller;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;


@RestController
public class BatchController {
    @GetMapping("/")
    public String getMethodName() {
        return "Hello Batch!!";
    }
}
// 배치(Batch)
//  - 사람이 안해도 컴퓨터가 자동으로 반복 하는 작업을 해주는것!
//  - 자동화(서버에서 자동으로 - 백그라운드)
//  - 서버가 켜져 있어야된다. 
//  - 배치를 사용하겠다라는 스위치 On