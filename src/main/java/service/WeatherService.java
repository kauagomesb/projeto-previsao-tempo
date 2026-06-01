package service;

import model.Weather;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;

import org.json.JSONObject;


public class WeatherService {
    private static final String API_KEY = System.getenv("OPENWEATHER_API_KEY");

    public Weather buscarClima (String cidade){
        Weather weather = new Weather();

        try{
            String cidadeCodificada = URLEncoder.encode(cidade, StandardCharsets.UTF_8);

            String urlString = "https://api.openweathermap.org/data/2.5/weather?q=" + cidadeCodificada + "&appid=" + API_KEY + "&units=metric&lang=pt_br";

            URL url = new URL(urlString);
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod("GET");

            BufferedReader reader = new BufferedReader(
                new InputStreamReader(
                conn.getInputStream(),
                StandardCharsets.UTF_8
                )
            );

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
            System.out.println("Erro ao buscar clima. ");
            return null;
        }

        return weather;

    }
}

