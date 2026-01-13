package br.java.alura.starwars;

import com.google.gson.*;
import java.io.IOException;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        StarWarsService service = new StarWarsService();
        Gson gson = new Gson();

        try {

            System.out.print("Digite o nome do personagem: ");
            String nome = sc.nextLine();


            String jsonResposta = service.buscarPersonagem(nome);


            JsonObject json = gson.fromJson(jsonResposta, JsonObject.class);
            JsonArray result = json.getAsJsonArray("result");


            if (result == null || result.isEmpty()) {
                throw new PersonagemNaoEncontradoException(
                        "Personagem não encontrado na galáxia 😢"
                );
            }


            JsonObject properties =
                    result.get(0)
                            .getAsJsonObject()
                            .getAsJsonObject("properties");

            Personagem personagem =
                    gson.fromJson(properties, Personagem.class);


            System.out.println("\nPersonagem encontrado:");
            System.out.println("Nome: " + personagem.name());
            System.out.println("Gênero: " + personagem.gender());


            System.out.println("\nVeículos:");

            if (personagem.vehicles().isEmpty()) {
                System.out.println("Este personagem não possui veículos.");
            } else {
                for (String urlVeiculo : personagem.vehicles()) {

                    String jsonVeiculo = service.buscarPorUrl(urlVeiculo);

                    JsonObject jsonV = gson.fromJson(jsonVeiculo, JsonObject.class);
                    JsonObject propV =
                            jsonV.getAsJsonObject("result")
                                    .getAsJsonObject("properties");

                    Veiculo veiculo = gson.fromJson(propV, Veiculo.class);

                    System.out.println("- " + veiculo.name());
                }
            }

        } catch (PersonagemNaoEncontradoException e) {
            System.out.println(e.getMessage());

        } catch (IOException | InterruptedException e) {
            System.out.println("Erro ao consultar a API.");
        }
    }
}
