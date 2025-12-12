package es.palomafp.aadd.inm.dao.jdbc;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import es.palomafp.aadd.inm.dao.IPaisDAO;
import es.palomafp.aadd.inm.gestor.GestorConexionJDBC;
import es.palomafp.aadd.inm.vo.Continente;
import es.palomafp.aadd.inm.vo.Pais;

/**
 *
 * PaisDaoJDBC: Clase que implementa el interfaz IPaisDAO
 * 
 * @author Isidoro Nevares Martín - IES Virgen de la Paloma
 * @date 31 oct 2025
 */
public class PaisDaoJDBC implements IPaisDAO {

	@Override
	public List<Pais> obtenerListaPaisesAmericanosEmpiezanSa() {
		List<Pais> listaPaises = null;
		String sentenciaSQL = """
				SELECT *
				FROM T_PAIS p join T_CONTINENTE c
				on cod_continente= codigo
				WHERE codigo='02' AND p.nombre_pais LIKE 'Sa%'
				""";

		// try con recursos "cerrables": Connection, Statement, ResultSet
		try (Connection conexion = GestorConexionJDBC.obtenerConexionJDBC();
				Statement stm = conexion.createStatement();
				ResultSet resultado = stm.executeQuery(sentenciaSQL);) {
			listaPaises = new ArrayList<Pais>();
			while (resultado.next()) {
				// Completar los atributos de continente
				Continente continente = new Continente();
				continente.setCodigo(resultado.getString("codigo"));
				continente.setNombreContinente(resultado.getString("nombre_continente"));

				Pais pais = new Pais();
				pais.setIdentificador(resultado.getInt("identificador"));
				pais.setNombrePais(resultado.getString("nombre_pais"));
				pais.setCapital(resultado.getString("capital"));
				pais.setContinente(continente);
				
				listaPaises.add(pais);
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return listaPaises;
	}

	@Override
	public void actualizarPais(Pais pais) {
		String sentenciaSQL = "update  T_PAIS  set capital= '%s' WHERE identificador=%d";
		sentenciaSQL = String.format(sentenciaSQL, pais.getCapital(), pais.getIdentificador());

		// try con recursos "cerrables": Connection, Statement
		try (Connection conexion = GestorConexionJDBC.obtenerConexionJDBC();
				Statement stm = conexion.createStatement();) {
			stm.executeUpdate(sentenciaSQL);
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	@Override
	public Pais obtenerPaisPorID(int identificador) {
		Pais pais = null;
		String sentenciaSQL = """
				SELECT *
				FROM T_PAIS p join T_CONTINENTE c
				on cod_continente= codigo
				WHERE identificador=%d
				""";
		sentenciaSQL = String.format(sentenciaSQL, identificador);

		// try con recursos "cerrables": Connection, Statement, ResultSet
		try (Connection conexion = GestorConexionJDBC.obtenerConexionJDBC();
				Statement stm = conexion.createStatement();
				ResultSet resultado = stm.executeQuery(sentenciaSQL);) {
			if (resultado.next()) {
				// Completar los atributos de continente
				Continente continente = new Continente();
				continente.setCodigo(resultado.getString("codigo"));
				continente.setNombreContinente(resultado.getString("nombre_continente"));

				pais = new Pais();
				pais.setIdentificador(resultado.getInt("identificador"));
				pais.setNombrePais(resultado.getString("nombre_pais"));
				pais.setCapital(resultado.getString("capital"));
				pais.setContinente(continente);
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return pais;
	}

}
