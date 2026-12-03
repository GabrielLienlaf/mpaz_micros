package mpaz.equipo.model;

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
@Table(name = "equipos")
public class Equipo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "nombre")
    private String nombre;

    @JsonProperty("categoria_id")
    @Column(name = "categoria_id")
    private Long categoriaId;

    @Column(name = "marca")
    private String marca;

    @Column(name = "modelo")
    private String modelo;

    @Column(name = "stock_total")
    private Integer stockTotal;

    @Column(name = "estado")
    private String estado;

    // @Column(name = "ubicacion_panol")
    // private String ubicacionPanol;

    // @Column(name = "ubicacion_tecnica")
    // private String ubicacionTecnica;

}

