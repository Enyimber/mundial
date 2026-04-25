package com.mundial.app.Entidades;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Document(collection = "asociaciones")
public class Asociacion {

    @Id
    private String id;
    private String nombre;
    private String pais;
    private String presidente;
    private int anioFundacion;
    private String logoUrl;
	public void setId(String id2) {
		// TODO Auto-generated method stub
		
	}
	public String getNombre() {
		return nombre;
	}
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	public String getPais() {
		return pais;
	}
	public void setPais(String pais) {
		this.pais = pais;
	}
	public String getPresidente() {
		return presidente;
	}
	public void setPresidente(String presidente) {
		this.presidente = presidente;
	}
	public int getAnioFundacion() {
		return anioFundacion;
	}
	public void setAnioFundacion(int anioFundacion) {
		this.anioFundacion = anioFundacion;
	}
	public String getLogoUrl() {
		return logoUrl;
	}
	public void setLogoUrl(String logoUrl) {
		this.logoUrl = logoUrl;
	}
}
