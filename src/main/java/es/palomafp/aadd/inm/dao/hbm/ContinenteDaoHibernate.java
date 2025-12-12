package es.palomafp.aadd.inm.dao.hbm;

import org.hibernate.HibernateException;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.MutationQuery;

import es.palomafp.aadd.inm.dao.IContinenteDAO;
import es.palomafp.aadd.inm.gestor.GestorSesionesHibernate;
import es.palomafp.aadd.inm.vo.Continente;

/**
 *
 * ContinenteDaoJDBC: Clase que implementa el interfaz IContinenteDAO
 * 
 * @author Isidoro Nevares Martín - IES Virgen de la Paloma
 * @date 31 oct 2025
 */
public class ContinenteDaoHibernate implements IContinenteDAO {

	@Override
	public void anyadirContinente(Continente continente) {
		Transaction transaccion = null;

		// try con recursos "cerrables": Connection, Statement
		try (Session sesion = GestorSesionesHibernate.getSession();) {
			transaccion = sesion.beginTransaction();

			sesion.persist(continente);

			transaccion.commit();
		} catch (HibernateException e) {
			e.printStackTrace();
		}
	}

	@Override
	public void eliminarContinentePorCodigo(String codigo) {
		Transaction transaccion = null;

		try (Session sesion = GestorSesionesHibernate.getSession();) {
			transaccion = sesion.beginTransaction();

			String sentenciaBorradoPaisesHQL = "DELETE FROM Pais p WHERE p.continente.codigo = :codigo";
			// Obsoleto
			// Query senteciaBorradoPaises = sesion.createQuery(sentenciaBorradoPaisesHQL, Pais.class);
			MutationQuery senteciaBorradoPaises = sesion.createMutationQuery(sentenciaBorradoPaisesHQL);
			senteciaBorradoPaises.setParameter("codigo", codigo);
			senteciaBorradoPaises.executeUpdate();
			
			String sentenciaBorradoContinenteHQL = "DELETE FROM Continente WHERE codigo= :codigo";
			MutationQuery sentenciaBorradoContinente = sesion.createMutationQuery(sentenciaBorradoContinenteHQL);
			sentenciaBorradoContinente.setParameter("codigo", codigo);
			sentenciaBorradoContinente.executeUpdate();

			transaccion.commit();
		} catch (HibernateException e) {
			e.printStackTrace();
		}

	}
}
