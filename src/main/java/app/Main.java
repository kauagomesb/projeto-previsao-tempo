package app;

import java.io.Console;
import model.Weather;
import service.WeatherService;

public class Main {
    public static void main (String[] args){

        //Usando console por conta do Scanner estar dando problema em nomes de cidades com acentuação
        Console console = System.console();

        String cidade = console.readLine("Digite a cidade: ");

        //Criação da vaiável service do tipo WeatherService para poder chamar a API
        WeatherService service = new WeatherService();

        //Chama-se o método para receber um objeto com os dados do clima(utilização da API)
        Weather clima = service.buscarClima(cidade);

        if(clima != null) {

        System.out.println("\n--- CLIMA ---");
        System.out.println("Temperatura: " + clima.getTemperatura() + "\u00B0C");
        System.out.println("Umidade: " + clima.getUmidade() + "%");
        System.out.println("Descrição: " + clima.getDescricao());
        } else {
            System.out.println("Não foi possível obter o clima. Verifique se a cidade foi escrita corretamente ou se você está sem conexão com a internet. ");
        }

    }
}
