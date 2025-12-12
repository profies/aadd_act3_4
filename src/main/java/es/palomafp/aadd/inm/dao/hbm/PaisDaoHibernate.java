package es.palomafp.aadd.inm.dao.hbm;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.SelectionQuery;

import es.palomafp.aadd.inm.dao.IPaisDAO;
import es.palomafp.aadd.inm.gestor.GestorSesionesHibernate;
import es.palomafp.aadd.inm.vo.Pais;

/**
 *
 * PaisDaoJDBC: Clase que implementa el interfaz IPaisDAO
 * 
 * @author Isidoro Nevares Martín - IES Virgen de la Paloma
 * @date 31 oct 2025
 */
public class PaisDaoHibernate implements IPaisDAO {
	private Transaction transaccion = null;

	@Override
	public List<Pais> obtenerListaPaisesAmericanosEmpiezanSa() {
		List<Pais> listaPaises = null;
		String sentenciaHQL = """
				SELECT p
				FROM Pais p JOIN FETCH p.continente
				WHERE p.continente.codigo ='02'
				AND p.nombrePais LIKE 'Sa%'
				""";
		// try con recursos "cerrables": Session
		try (Session sesion = GestorSesionesHibernate.getSession();) {
			// Obsoleto
			// Query<Pais> sentenciaConsulta = sesion.createQuery(sentenciaHQL, Pais.class);

			SelectionQuery<Pais> sentenciaConsulta = sesion.createSelectionQuery(sentenciaHQL, Pais.class);
			listaPaises = sentenciaConsulta.getResultList();

		} catch (Exception e) {
			e.printStackTrace();
		}
		return listaPaises;
	}

	@Override
	public void actualizarPais(Pais pais) {

		// try con recursos "cerrables": Session
		try (Session sesion = GestorSesionesHibernate.getSession();) {
			transaccion = sesion.beginTransaction();

			if (!sesion.contains(pais))
				sesion.merge(pais);

			transaccion.commit();
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	@Override
	public Pais obtenerPaisPorID(int identificador) {
		Pais pais = null;

		// try con recursos "cerrables": Session
		try (Session sesion = GestorSesionesHibernate.getSession();) {
			pais = sesion.find(Pais.class, identificador);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return pais;
	}

}
