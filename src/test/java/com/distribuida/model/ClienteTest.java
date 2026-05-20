package com.distribuida.model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class ClienteTest {

    private Cliente cliente;

    @BeforeEach
    public void setup(){
        cliente = new Cliente(1,
                "1725343006",
                "Jair",
                "Burga",
                "Tumbaco",
                "0960472010",
                "jair@gmail.com");


    }
    @Test
    public void testClienteConstructorAndGetter(){
        assertAll("Pruebas unitarias constructor cliente",
                () -> assertEquals(1,cliente.getIdCliente()),
                () -> assertEquals("1725343006",cliente.getCedula()),
                () -> assertEquals("Jair",cliente.getNombre()),
                () -> assertEquals("Burga",cliente.getApellido()),
                () -> assertEquals("Tumbaco",cliente.getDireccion()),
                () -> assertEquals("0960472010",cliente.getTelefono()),
                () -> assertEquals("jair@gmail.com",cliente.getCorreo())
                );
        System.out.println(cliente.toString());
    }

    @Test
    public void testClientesSetters(){
        cliente.setIdCliente(2);
        cliente.setCedula("1725343000");
        cliente.setNombre("Michael");
        cliente.setApellido("Rodriguez");
        cliente.setDireccion("Yaruco");
        cliente.setTelefono("1800000");
        cliente.setCorreo("milkoingear@gmail.com");

        assertAll("Pruebas unitarias constructor cliente",
                () -> assertEquals(2,cliente.getIdCliente()),
                () -> assertEquals("1725343000",cliente.getCedula()),
                () -> assertEquals("Michael",cliente.getNombre()),
                () -> assertEquals("Rodriguez",cliente.getApellido()),
                () -> assertEquals("Yaruco",cliente.getDireccion()),
                () -> assertEquals("1800000",cliente.getTelefono()),
                () -> assertEquals("milkoingear@gmail.com",cliente.getCorreo())
        );
        System.out.println(cliente.toString());


    }
    @Test
    public void testClienteToString(){
        String str = cliente.toString();
        assertAll("Validar datos de clientes con toString",
                () -> assertTrue(str.contains("1")),
                () -> assertTrue(str.contains("1725343006")),
                () -> assertTrue(str.contains("Jair")),
                () -> assertTrue(str.contains("Burga")),
                () -> assertTrue(str.contains("Tumbaco")),
                () -> assertTrue(str.contains("0960472010")),
                () -> assertTrue(str.contains("jair@gmail.com"))
        );
        System.out.println(cliente);

    }


}
