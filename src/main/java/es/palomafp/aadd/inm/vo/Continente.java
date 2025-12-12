package es.palomafp.aadd.inm.vo;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

/**
 *
 * Continente: Clase que se usa para mapear la tabla de continentes
 * @author Isidoro Nevares Martín - IES Virgen de la Paloma
 * @date 5 dic 2025
 * 
 * 
 */

@Entity
@Table(name="T_CONTINENTE")
public class Continente {
	@Id
	@Column(name="codigo", columnDefinition = "char(2)")
	private String codigo;
	
	@Column(name="nombre_continente", length=30, nullable=true)
	private String nombreContinente;

	public String getCodigo() {
		return codigo;
	}

	public void setCodigo(String codigo) {
		this.codigo = codigo;
	}

	public String getNombreContinente() {
		return nombreContinente;
	}

	public void setNombreContinente(String nombreContinente) {
		this.nombreContinente = nombreContinente;
	}

	@Override
	public String toString() {
		return "Continente [codigo=" + codigo + ", nombreContinente=" + nombreContinente + "]\n";
	}
}

