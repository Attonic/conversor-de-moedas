import com.google.gson.Gson;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class ConverterMoeda {

    private static final String API_KEY = System.getenv("EXCHANGERATE_API_KEY");
    private static final String URL = "https://v6.exchangerate-api.com/v6/" + API_KEY + "/latest/USD";

    public Moeda buscarTaxas() {
        URI endereco = URI.create(URL);

        HttpRequest request = HttpRequest.newBuilder()
                .uri(endereco)
                .build();

        try {
            HttpResponse<String> response = HttpClient
                    .newHttpClient()
                    .send(request, HttpResponse.BodyHandlers.ofString());

            return new Gson().fromJson(response.body(), Moeda.class);

        } catch (Exception e) {
            throw new RuntimeException("Erro ao buscar taxas: " + e.getMessage());
        }
    }
}

