package mpaz.detalleSolicitud.client;


import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import mpaz.detalleSolicitud.dto.EquipoDto;
import mpaz.detalleSolicitud.dto.SolicitudDto;


@Service
public class ExternalServiceClient { 

    private final WebClient webClient;

    @Value("${EQUIPO_SERVICE_URL:http://localhost:8082}")
    private String equipoServiceUrl;

    @Value("${SOLICITUD_SERVICE_URL:http://localhost:8081}")
    private String solicitudServiceUrl;
    public ExternalServiceClient(WebClient webClient) {
        this.webClient = webClient;
    }

    public EquipoDto obtenerEquipo(Long equipoId) {
        try {
            return webClient.get()
                    .uri(equipoServiceUrl + "/api/v1/equipo/{id}", equipoId)
                    .retrieve()
                    .bodyToMono(EquipoDto.class)
                    .block();
        }
        catch (Exception e) {
            System.out.println("ERROR AL CONSULTAR EQUIPO: " + e.getMessage());
            e.printStackTrace();
            return null;
        }

        
    }

    public SolicitudDto obtenerSolicitud(Long solicitudId) {
        try {
            return webClient.get()
                    .uri(solicitudServiceUrl + "/api/v1/solicitud/{id}", solicitudId)
                    .retrieve()
                    .bodyToMono(SolicitudDto.class)
                    .block();
        }
        catch (Exception e) {
            System.out.println("ERROR AL CONSULTAR SOLICITUD: " + e.getMessage());
            e.printStackTrace();
            return null;
        }

    }

    
}