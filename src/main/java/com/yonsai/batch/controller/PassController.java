package com.yonsai.batch.controller;

public class PassController {
    
}

/*
PT 이용권 만료 처리 배치를 만들어보기!
 - 배치 (시간 지나면 자동 정리!)

데이터모델
 - PT이용권
   회원 이름
   만료 여부(active / expired ) 

오늘은 서버 메모리에 사용!

전체 실행 순서
웹 = 이용권 등록
서비스 = 이용권 보관
배치 = 만료 처리 

[웹 요청]
   ↓
[PassService]
   ↓ 
(매일 자정)
   ↓
[PassExpiredBatch]

웹과 배치가 service를 공유해서 기능을 만든다.
*/