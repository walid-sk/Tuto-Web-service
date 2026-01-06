package com.imt.framework.web.tuto.entities;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

public class LivreTest {

    @Test
    public void testLivreCreation() {
        // Given & When
        Livre livre = new Livre();
        livre.setId(1);
        livre.setTitre("Test Book");
        livre.setAuteur("Test Author");
        livre.setPrice(19.99);

        // Then
        assertThat(livre.getId()).isEqualTo(1);
        assertThat(livre.getTitre()).isEqualTo("Test Book");
        assertThat(livre.getAuteur()).isEqualTo("Test Author");
        assertThat(livre.getPrice()).isEqualTo(19.99);
    }

    @Test
    public void testLivreToString() {
        // Given
        Livre livre = new Livre();
        livre.setId(1);
        livre.setTitre("1984");
        livre.setAuteur("George Orwell");
        livre.setPrice(12.50);

        // When
        String result = livre.toString();

        // Then
        assertThat(result).contains("1984");
        assertThat(result).contains("George Orwell");
    }
}