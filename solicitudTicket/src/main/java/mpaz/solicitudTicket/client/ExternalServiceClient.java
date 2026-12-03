package mpaz.solicitudTicket.client;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import mpaz.solicitudTicket.dto.UsuarioDto;

@Service
public class ExternalServiceClient { 

    private final WebClient webClient;

    @Value("${USUARIO_SERVICE_URL:http://localhost:8083}")
    private String usuarioServiceUrl;

    public ExternalServiceClient(WebClient webClient) {
        this.webClient = webClient;
    }

    public UsuarioDto obtenerUsuario(Long usuarioId) {
        try {
            return webClient.get()
                    .uri(usuarioServiceUrl + "/api/v1/usuario/{id}", usuarioId)
                    .retrieve()
                    .bodyToMono(UsuarioDto.class)
                    .block();
        }
        catch (Exception e) {
            System.out.println("ERROR AL CONSULTAR USUARIO: " + e.getMessage());
            e.printStackTrace();
            return null;
        }
    }
}
