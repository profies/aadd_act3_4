package es.palomafp.aadd.inm.dao.jdbc;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;

import es.palomafp.aadd.inm.dao.IContinenteDAO;
import es.palomafp.aadd.inm.gestor.GestorConexionJDBC;
import es.palomafp.aadd.inm.vo.Continente;

/**
 *
 * ContinenteDaoJDBC: Clase que implementa el interfaz IContinenteDAO
 * 
 * @author Isidoro Nevares Martín - IES Virgen de la Paloma
 * @date 31 oct 2025
 */
public class ContinenteDaoJDBC implements IContinenteDAO {

	@Override
	public void anyadirContinente(Continente continente) {
		String sentenciaSQL = "INSERT INTO T_CONTINENTE (codigo, nombre_continente) VALUES ('%s', '%s')";

		sentenciaSQL = String.format(sentenciaSQL, continente.getCodigo(), continente.getNombreContinente());

		// try con recursos "cerrables": Connection, Statement
		try (Connection conexion = GestorConexionJDBC.obtenerConexionJDBC();
				Statement stm = conexion.createStatement();) {
			stm.executeUpdate(sentenciaSQL);
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	@Override
	public void eliminarContinentePorCodigo(String codigo) {
		String sentenciaBorradoPaisesSQL = "DELETE FROM T_PAIS WHERE cod_continente='%s'";
		sentenciaBorradoPaisesSQL = String.format(sentenciaBorradoPaisesSQL, codigo);

		String sentenciaBorradoContinenteSQL = "DELETE FROM T_CONTINENTE WHERE codigo='%s'";
		sentenciaBorradoContinenteSQL = String.format(sentenciaBorradoContinenteSQL, codigo);

		// try con recursos "cerrables": Connection, Statement
		try (Connection conexion = GestorConexionJDBC.obtenerConexionJDBC();
				Statement stm = conexion.createStatement();) {

			// Se desactiva 'autocommit' para manejar la transacción manualmente
			conexion.setAutoCommit(false);
			stm.executeUpdate(sentenciaBorradoPaisesSQL);
			stm.executeUpdate(sentenciaBorradoContinenteSQL);

			// Confirmamos la transacción
			conexion.commit();
		} catch (SQLException e) {
			e.printStackTrace();
		}

	}
}
