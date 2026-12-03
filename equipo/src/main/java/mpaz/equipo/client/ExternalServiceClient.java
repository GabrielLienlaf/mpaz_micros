package mpaz.equipo.client;


import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import mpaz.equipo.dto.CategoriaDto;

@Service
public class ExternalServiceClient { 

    private final WebClient webClient;

    @Value("${CATEGORIA_SERVICE_URL:http://localhost:8084}")
    private String categoriaServiceUrl;

    public ExternalServiceClient(WebClient webClient) {
        this.webClient = webClient;
    }

    public CategoriaDto obtenerCategoria(Long categoriaId) {
        try {
            return webClient.get()
                    .uri(categoriaServiceUrl + "/api/v1/categoria/{id}", categoriaId)
                    .retrieve()
                    .bodyToMono(CategoriaDto.class)
                    .block();
        }
        catch (Exception e) {
            System.out.println("ERROR AL CONSULTAR CATEGORIA: " + e.getMessage());
            e.printStackTrace();
            return null;
        }
    }
}
