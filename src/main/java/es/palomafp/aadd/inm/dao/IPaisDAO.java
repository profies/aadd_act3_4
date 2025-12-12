package es.palomafp.aadd.inm.dao;

import java.util.List;

import es.palomafp.aadd.inm.vo.Pais;

/**
 *
 * IPaisDAO: Interfaz que define las operaciones de acceso a datos para País.
 * 
 * @author Isidoro Nevares Martín - IES Virgen de la Paloma
 * @date 31 oct 2025
 */
public interface IPaisDAO {
	Pais obtenerPaisPorID(int identificador);
	List<Pais> obtenerListaPaisesAmericanosEmpiezanSa();
	void actualizarPais(Pais pais);
}
