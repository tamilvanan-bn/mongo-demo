package com.blocks.mongo_demo;

import org.springframework.boot.SpringApplication;

public class TestMongoDemoApplication {

	public static void main(String[] args) {
		SpringApplication.from(MongoDemoApplication::main).with(TestcontainersConfiguration.class).run(args);
	}

}
