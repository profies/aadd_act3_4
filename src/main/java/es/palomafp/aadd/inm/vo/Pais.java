package es.palomafp.aadd.inm.vo;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

/**
 *
 * Continente: Clase que se usa para mapear la tabla de Países
 * @author Isidoro Nevares Martín - IES Virgen de la Paloma
 * @date 5 dic 2025
 * 
 * 
 */

@Entity
@Table(name="T_PAIS")
public class Pais {
	@Id
	@Column(name="identificador")
	private int identificador;
	
	@Column(name="nombre_pais", length=50)
	private String nombrePais;
	
	@Column(name="capital", length=20)
	private String capital;
	
	@ManyToOne(fetch = FetchType.EAGER)
	@JoinColumn(name="cod_continente")
	private Continente continente;

	public int getIdentificador() {
		return identificador;
	}

	public void setIdentificador(int identificador) {
		this.identificador = identificador;
	}

	public String getNombrePais() {
		return nombrePais;
	}

	public void setNombrePais(String nombrePais) {
		this.nombrePais = nombrePais;
	}

	public String getCapital() {
		return capital;
	}

	public void setCapital(String capital) {
		this.capital = capital;
	}

	public Continente getContinente() {
		return continente;
	}

	public void setContinente(Continente continente) {
		this.continente = continente;
	}
 
	@Override
	public String toString() {
		return "Pais [identificador=" + identificador + ", nombrePais=" + nombrePais + ", capital=" + capital
				+ ", continente=" + continente + "]\n";
	}	
}

