package com.mycompany.proyect_properties.repository;

import com.mycompany.proyect_properties.domain.Usuario;
import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.mongodb.test.autoconfigure.DataMongoTest;

import static org.junit.jupiter.api.Assertions.*;

@DataMongoTest
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
class UsuarioRepositoryTest {

    @Autowired //injection de dependencias
    private UsuarioRepository usuarioRepository;

    @Test
    @Order(1)
    void insert(){
        Usuario usuario = new Usuario(null, "Gloria", "Alejandra", "Rodriguez", "Torres");
        Usuario usuarioguardado = usuarioRepository.save(usuario);

        assertNotNull(usuarioguardado.getId()); //Verificando si el usuario se inserto y devolvio el object id

        Usuario usuarioTest = usuarioRepository.findById(usuarioguardado.getId()).orElse(null);
        assertNotNull(usuarioTest); //Pregunta si el usuario existe
        assertEquals(usuarioguardado.getId(), usuarioTest.getId()); //Verificando si el id del usuario guardado es igual al id del usuario encontrado
        assertEquals("Gloria", usuarioTest.getPrimerNombre()); //Verificando si el primer nombre del usuario encontrado es igual al primer nombre del usuario guardado
        assertEquals("Alejandra", usuarioTest.getSegundoNombre());
        assertEquals("Rodriguez", usuarioTest.getPrimerApellido());
        assertEquals("Torres", usuarioTest.getSegundoApellido());
    }

    @Test
    @Order(2)
    void update(){
        Usuario usuario = new Usuario(null, "Gloria", "Alejandra", "Rodriguez", "Torres");
        Usuario usuarioguardado = usuarioRepository.save(usuario);

        assertNotNull(usuarioguardado.getId()); //Verificando si el usuario se inserto y devolvio el object id

        Usuario usuarioTest = usuarioRepository.findById(usuarioguardado.getId()).orElse(null);
        usuarioTest.setPrimerNombre("Angel");
        usuarioTest.setSegundoNombre("Humberto");
        usuarioTest.setPrimerApellido("Ortiz");
        usuarioTest.setSegundoApellido("Gamarra");
        usuarioRepository.save(usuarioTest);

        Usuario usuarioTestModificado = usuarioRepository.findById(usuarioTest.getId()).orElse(null);
        assertNotNull(usuarioTestModificado.getId()); //Verificando si el usuario se inserto y devolvio el object id
        assertEquals("Angel", usuarioTestModificado.getPrimerNombre());
        assertEquals("Humberto", usuarioTestModificado.getSegundoNombre());
        assertEquals("Gamarra", usuarioTestModificado.getPrimerApellido());
        assertEquals("Ortiz", usuarioTestModificado.getSegundoApellido());
    }
    @Test
    @Order(3)
    void delete(){
        Usuario usuario = new Usuario(null, "Gloria", "Alejandra", "Rodriguez", "Torres");
        Usuario usuarioguardado = usuarioRepository.save(usuario);

        assertNotNull(usuarioguardado.getId()); //Verificando si el usuario se inserto y devolvio el object id

        Usuario usuarioTest = usuarioRepository.findById(usuarioguardado.getId()).orElse(null);
        usuarioRepository.delete(usuarioTest);

        Usuario usuarioTestEliminado = usuarioRepository.findById(usuarioTest.getId()).orElse(null);
        assertEquals(usuarioTestEliminado, null);
    }

}
