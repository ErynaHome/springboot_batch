package com.yonsai.batch.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

@Service
public class PassService {
    
    // 1. 서비스 안에 여러개의 데이터를 저장하는 리스트
    private final List<String> passes = 
                        new ArrayList<>();

    // 2. 실제 데이터를 추가하는 메서드 (등록)
    public void register(String name){
        passes.add(name);
    }
    // 3. 배치가 list의 정보를 가져 갈 수 있도록 메서드 (조회)
    public List<String> getAll(){
        return passes;
    }

    // 4. 만료 처리를 하는 메서드 (처리)
    public void expire(String name){
        System.out.println("만료 처리됨: " + name);
    }
}
