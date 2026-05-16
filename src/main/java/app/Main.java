package app;

import java.util.Scanner;

import model.Weather;
import service.WeatherService;

public class Main {
    public static void main (String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.println("Digite o nome da cidade: ");
        String cidade = sc.nextLine();

        //Criação da vaiável service do tipo WeatherService para poder chamar a API
        WeatherService service = new WeatherService();

        //Chama-se o método para receber um objeto com os dados do clima(utilização da API)
        Weather clima = service.buscarClima(cidade);

        System.out.println("\n--- CLIMA ---");
        System.out.println("Temperatura: " + clima.getTemperatura() + "°C");
        System.out.println("Umidade: " + clima.getUmidade() + "%");
        System.out.println("Descrição: " + clima.getDescricao());

        sc.close();
    }
}
