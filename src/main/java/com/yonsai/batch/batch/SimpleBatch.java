package com.yonsai.batch.batch;

import java.time.LocalDate;

import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

// 여기 클래스에 자동화 시킬 내용들을 작성하면 된다.
// 아래 클래스의 객체를 생성해서 스프링부트가 자동으로 실행해야
// 되기 때문에 simpleBatch객체를 생성해서 스프링부트가 
// 컨테이너에서 관리 할 수있도록! 

@Component
public class SimpleBatch {
    //서버 시작 후 2분 뒤 1회 실행 
    // 아래처럼 메서드만 작성해 놓으면 batch 스위치가 어떤 메서드를
    // 실행해야될 지 구분을 못한다. 
    // initialDelay = 서버가 처음 실행하고 나서 몇초? 몇 분 
    //                있다가 run()메서드를 실행할 것
    //                ms - 1초 = 1000ms
    //  fixedDelay  = 이전 작업이 끝나고 나서 또 할꺼니?

    @Scheduled(initialDelay = 120000,fixedDelay = Long.MAX_VALUE)
    public void  run(){
        System.out.println("------- 배치 실행------");
        System.out.println("사람이 누르지 않습니다.!");
        System.out.println("서버가 켜진 뒤 2분뒤 자동으로 실행합니다.");
        System.out.println("---------------------");
    }

    // 매 시간 마다 (5분에 한번씩,10분에 한번씩)
    // cron - 시간표 문법 총 6칸으로 이루어져 있다.
    // @Scheduled(초 분 시 일 월 요일)
    //  - 정해진 시간 마다 자동으로 메서드를 실행하는 기능!
    //  매 5분마다 정확히 0초에 실행 된다.
    // 서버들 마다 실행하는 시간이 다를 수 있기 때문세 yaml 파일에 
    // 시간 설정을 해야된다.
    @Scheduled(cron = "0 */5 * * * *")
    public void run2(){
        System.out.println("5분마다 자동 실행해라!");
    }
    //매일 새벽 1시에 실행되는 메서드 만들기 
    @Scheduled(cron = "0 0 1 * * *")
    public void run3(){
        System.out.println("매일 새벽 1시에 실행됩니다.");
    }

    // 특정 요일(월요일마다 새벽1시에 실행되는 메서드 만들기)
    /*
    요일을 줄 때 숫자로 표현이 된다. 
    1 - 월요일
    2 - 화
    3 - 수
    4 - 목
    5 - 금
    6 - 토

    0 또는 7 = 일요일 
    
    */
    @Scheduled(cron = "0 0 1 * * 1")
    public void run4(){
        System.out.println("매주 월요일 새벽 1시 실행!");
    }

    // 월요일 부터 금요일까지만 새벽 1시에 자동으로 실행!
    @Scheduled(cron = "0 0 1 * * 1-5")
    public void run5(){
        System.out.println("월요일~금요일 새벽 1시 실행!");
    }

    // 매월 첫 번째 월요일 새벽1시 
    @Scheduled(cron = "0 0 1 * * 1")
    public void run6(){
        if(LocalDate.now().getDayOfMonth() <= 7){
            System.out.println("이번달 첫번째 월요일");
        }
    }
}
