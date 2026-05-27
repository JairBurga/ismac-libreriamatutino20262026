package com.distribuida;

import com.distribuida.model.Autor;
import com.distribuida.model.Categoria;
import com.distribuida.model.Cliente;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class LibreriaApplication {

	public static void main(String[] args) {
		SpringApplication.run(LibreriaApplication.class, args);
		System.out.println("HOLA MUNDO DESDE SPRING BOOT!!!.....");

		Cliente cliente = new Cliente(1,
				"1725343006",
				"Jair",
				"Burga",
				"Tumbaco",
				"1725343006",
				"jairb@gmail.com");

		Categoria categoria = new Categoria(1,
				"Ficción",
				"Libros de literatura y narrativas de ficción");


		Autor autor = new Autor(1,
				"Gabriel", "García Márquez",
				"Colombia",
				"Aracataca",
				"0999999999",
				"gabito@email.com");

	}

}
