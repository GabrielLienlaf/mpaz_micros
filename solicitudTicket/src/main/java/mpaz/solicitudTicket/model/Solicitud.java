package mpaz.solicitudTicket.model;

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
public class Solicitud {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @JsonProperty("usuario_id")
    @Column(name = "usuario_id")
    private Long usuarioId;

    @Column(nullable = false)
    private String salaUtilizacion;
    
    @Column(nullable = false)
    private String fechaPlanificada;

    @Column(nullable = false)
    private String estadoTicket;

    @Column(nullable = false)
    private String fechaCreacion;

    @Column(nullable = true)
    private String comentario_gestion;




}
