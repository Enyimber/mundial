package com.mundial.app.Entidades;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.DBRef;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Document(collection = "competiciones")
public class Competicion {

    @Id
    private String id;
    private String nombre;
    private String temporada;
    private String tipo;      // Liga, Copa, Mundial, Torneo
    private String estado;    // Activa, Finalizada, Próxima
    private String fechaInicio;
    private String fechaFin;
    private String trofeoUrl;

    @DBRef
    private Asociacion asociacion;

    @DBRef
    private List<Club> clubes;

	public void setId(String id2) {
		// TODO Auto-generated method stub
		
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public String getTemporada() {
		return temporada;
	}

	public void setTemporada(String temporada) {
		this.temporada = temporada;
	}

	public String getTipo() {
		return tipo;
	}

	public void setTipo(String tipo) {
		this.tipo = tipo;
	}

	public String getEstado() {
		return estado;
	}

	public void setEstado(String estado) {
		this.estado = estado;
	}

	public String getFechaInicio() {
		return fechaInicio;
	}

	public void setFechaInicio(String fechaInicio) {
		this.fechaInicio = fechaInicio;
	}

	public String getFechaFin() {
		return fechaFin;
	}

	public void setFechaFin(String fechaFin) {
		this.fechaFin = fechaFin;
	}

	public String getTrofeoUrl() {
		return trofeoUrl;
	}

	public void setTrofeoUrl(String trofeoUrl) {
		this.trofeoUrl = trofeoUrl;
	}
}
