package com.__yhlas.demo_yhlas;

import org.springframework.boot.SpringApplication;

public class TestDemoYhlasApplication {

	public static void main(String[] args) {
		SpringApplication.from(DemoYhlasApplication::main).with(TestcontainersConfiguration.class).run(args);
	}

}
