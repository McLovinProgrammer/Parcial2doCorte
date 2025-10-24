package com.example.parcial2.repository;

import com.example.parcial2.adaptadores.Character;
import java.util.ArrayList;
import java.util.List;

public class CharacterRepository {

    public static List<Character> getSampleCharacters() {
        List<Character> characters = new ArrayList<>();
        characters.add(new Character("Rick Sanchez", "Alive", "Human", "https://rickandmortyapi.com/api/character/avatar/1.jpeg"));
        characters.add(new Character("Morty Smith", "Alive", "Human", "https://rickandmortyapi.com/api/character/avatar/2.jpeg"));
        characters.add(new Character("Summer Smith", "Alive", "Human", "https://rickandmortyapi.com/api/character/avatar/3.jpeg"));
        characters.add(new Character("Beth Smith", "Alive", "Human", "https://rickandmortyapi.com/api/character/avatar/4.jpeg"));
        characters.add(new Character("Jerry Smith", "Alive", "Human", "https://rickandmortyapi.com/api/character/avatar/5.jpeg"));
        characters.add(new Character("Abadango Cluster Princess", "Alive", "Alien", "https://rickandmortyapi.com/api/character/avatar/6.jpeg"));
        return characters;
    }

    public static List<Character> getCharactersFromApi() {
        return new ArrayList<>();
    }
}