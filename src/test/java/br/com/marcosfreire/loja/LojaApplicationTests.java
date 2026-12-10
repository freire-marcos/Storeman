package br.com.marcosfreire.loja;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Import;

@Import(TestcontainersConfiguration.class)
@SpringBootTest
class LojaApplicationTests {

	@Test
	void contextLoads() {
	}

}
