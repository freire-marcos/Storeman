package br.com.marcosfreire.loja;

import org.springframework.boot.SpringApplication;

public class TestLojaApplication {

	public static void main(String[] args) {
		SpringApplication.from(LojaApplication::main).with(TestcontainersConfiguration.class).run(args);
	}

}
