package com.yonsai.batch;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import com.yonsai.batch.batch.SimpleBatch;

@SpringBootTest
class BatchApplicationTests {


	// 우리가 만든 배치객체 가져오기 
	@Autowired
	SimpleBatch batch;

	@Test
	void contextLoads() {
	}

	// batch 스케줄러들은 배치 클래스가 스프링 객체를 정상적으로 생성했는지
	// 테스트 해야된다. 배치메서다가 에러없이 실행 되는지도 확인을 해야된다. 
	// 시간을 테스트하는것이 아니라 로직을 테스트한다.

	@Test 
	void 배치_빈이_정상적으로_생성된다(){
		// null 아니면 스프링 컨테이너에 정상 등록되는 것!
		assert batch != null;
	}
}
