package com.__yhlas.demo_yhlas;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Import;

@Import(TestcontainersConfiguration.class)
@SpringBootTest
class DemoYhlasApplicationTests {

	@Test
	void contextLoads() {
	}

}
