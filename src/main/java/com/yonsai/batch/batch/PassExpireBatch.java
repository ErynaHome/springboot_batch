package com.yonsai.batch.batch;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import com.yonsai.batch.service.PassService;

@Component //객체 생성해서 스프링배치가 사용할 수 있도록 객체 생성!
public class PassExpireBatch {
    
    @Autowired
    private PassService service;

    // 배치가 자동으로 동작할 수있도록 메서드설정
    //  매일 자정

    @Scheduled(cron = "0 0 0 * * *")
    public void expirePasses(){
        System.out.println(" ==== PT 이용권 만료 배치 실행 ===");

        for(String name : service.getAll()){
            service.expire(name);
        }

        System.out.println("==== 배치 종료 ====");
    }




    

}

// 실무에서는 생성자를 이용해서 데이터를 주입받는다!
    /*
    private final PassService service;
    public PassExpireBatch(PassService ser){
        this.service = ser;
        }
     */