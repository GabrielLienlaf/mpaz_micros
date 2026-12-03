package mpaz.detalleSolicitud.model;

import com.fasterxml.jackson.annotation.JsonProperty;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@NoArgsConstructor
@AllArgsConstructor
@Entity
@Data
@Table(name = "solicitud")
public class DSolicitud {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @JsonProperty("solicitud_id")
    @Column(name = "solicitud_id")
    private Long solicitudId;

    @JsonProperty("equipo_id")
    @Column(name = "equipo_id")
    private Long equipoId;

    @Column(nullable = false)
    private String comentarioDeSolicitud;
}