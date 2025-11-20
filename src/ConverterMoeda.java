import com.google.gson.Gson;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class ConverterMoeda {

    private static final String API_KEY = System.getenv("EXCHANGERATE_API_KEY");
    private static final String BASE_URL = "https://v6.exchangerate-api.com/v6/";

    public Moeda converter(String base, String alvo, double valor){
        if (API_KEY == null || API_KEY.isEmpty()){
            throw new RuntimeException("A chave de Api não foi encontrada");
        }
        URI endereco = URI.create(BASE_URL + API_KEY + "/pair/" + base + "/" + alvo + "/" + valor);

        HttpRequest request = HttpRequest.newBuilder().uri(endereco)
                .build();

        try {
            HttpResponse<String> response = HttpClient
                    .newHttpClient()
                    .send(request, HttpResponse.BodyHandlers.ofString());
            return new Gson().fromJson(response.body(), Moeda.class);
        } catch (Exception e){
            throw new RuntimeException("Não foi possível converter a moeda");
        }
    }
}
