package com.imt.framework.web.tuto.repositories;

import com.imt.framework.web.tuto.entities.Livre;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
public class LivreRepositoryTest {

    @Autowired
    private LivreRepository livreRepository;

    @Test
    public void testSaveAndFindLivre() {
        // Given
        Livre livre = new Livre();
        livre.setTitre("1984");
        livre.setAuteur("George Orwell");
        livre.setPrice(12.50);

        // When
        Livre savedLivre = livreRepository.save(livre);

        // Then
        assertThat(savedLivre.getId()).isNotNull();
        assertThat(savedLivre.getTitre()).isEqualTo("1984");
    }

    @Test
    public void testFindAll() {
        // Given
        Livre livre1 = new Livre();
        livre1.setTitre("Le Petit Prince");
        livre1.setAuteur("Saint-Exupéry");
        livre1.setPrice(15.99);

        Livre livre2 = new Livre();
        livre2.setTitre("Harry Potter");
        livre2.setAuteur("J.K. Rowling");
        livre2.setPrice(18.99);

        livreRepository.save(livre1);
        livreRepository.save(livre2);

        // When
        List<Livre> livres = livreRepository.findAll();

        // Then
        assertThat(livres).hasSize(2);
    }

    @Test
    public void testDeleteLivre() {
        // Given
        Livre livre = new Livre();
        livre.setTitre("Test Book");
        livre.setAuteur("Test Author");
        livre.setPrice(10.0);
        Livre savedLivre = livreRepository.save(livre);

        // When
        livreRepository.deleteById(savedLivre.getId());

        // Then
        Optional<Livre> deletedLivre = livreRepository.findById(savedLivre.getId());
        assertThat(deletedLivre).isEmpty();
    }

    @Test
    public void testGetBooksWithMaxPrice() {
        // Given
        Livre livre1 = new Livre();
        livre1.setTitre("Cheap Book");
        livre1.setAuteur("Author 1");
        livre1.setPrice(10.0);

        Livre livre2 = new Livre();
        livre2.setTitre("Expensive Book");
        livre2.setAuteur("Author 2");
        livre2.setPrice(50.0);

        livreRepository.save(livre1);
        livreRepository.save(livre2);

        // When
        List<Livre> cheapBooks = livreRepository.getBooksWithMaxPrice(20.0);

        // Then
        assertThat(cheapBooks).hasSize(1);
        assertThat(cheapBooks.get(0).getTitre()).isEqualTo("Cheap Book");
    }
}