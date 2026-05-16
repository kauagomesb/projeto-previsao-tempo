package service;

import model.Weather;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;

import org.json.JSONObject;


public class WeatherService {
    private static final String API_KEY = "7af6e416d0abeecedb831ecb1c357e83";

    public Weather buscarClima (String cidade){
        Weather weather = new Weather();

        try{
            String urlString = "https://api.openweathermap.org/data/2.5/weather?q=" + cidade + "&appid=" + API_KEY + "&units=metric";

            URL url = new URL(urlString);
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod("GET");

            BufferedReader reader = new BufferedReader(new InputStreamReader(conn.getInputStream()));

            String linha;
            StringBuilder resposta = new StringBuilder();

            while ((linha = reader.readLine()) != null) {
                resposta.append(linha);
            }
            
            reader.close();

            JSONObject json = new JSONObject(resposta.toString());

            double temp = json.getJSONObject("main").getDouble("temp");
            int umidade = json.getJSONObject("main").getInt("humidity");
            String descricao = json.getJSONArray("weather")
                .getJSONObject(0)
                .getString("description");

            weather.setTemperatura(temp);
            weather.setUmidade(umidade);
            weather.setDescricao(descricao);

        } catch (Exception e) {
            System.out.println("Erro ao buscar clima: " + e.getMessage());
        }

        return weather;

    }
}

