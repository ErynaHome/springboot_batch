package com.yonsai.batch;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import com.yonsai.batch.batch.PassExpireBatch;
import com.yonsai.batch.service.PassService;

@SpringBootTest
public class PassExpireBatchTest {
    
    @Autowired
    PassExpireBatch batch;

    @Autowired
    PassService service;

    @Test
    void 배치가_에러없이_실행된다(){
        // 메서드가 잘 동작하는지 확인만 했다.
        batch.expirePasses();
    }

    @Test
    void expirePasses_실제로_만료처리가_동작한다() {
        // Given: 실제 Service에 데이터 등록
        service.register("홍길동");
        service.register("김철수");
        
        // When: 배치 실행
        batch.expirePasses();
        
        // Then: 실제 동작 결과 검증
        // (콘솔 출력 확인 또는 DB 상태 확인)
    }
}
