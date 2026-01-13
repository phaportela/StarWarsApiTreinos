package br.java.alura.starwars;

import java.util.List;

public record Personagem(
        String name, String gender, List<String> vehicles, String homeworld)  {
}
