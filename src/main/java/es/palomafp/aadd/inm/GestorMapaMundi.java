package es.palomafp.aadd.inm;

import java.util.List;
import java.util.Scanner;

import es.palomafp.aadd.inm.dao.IContinenteDAO;
import es.palomafp.aadd.inm.dao.IPaisDAO;
import es.palomafp.aadd.inm.dao.hbm.ContinenteDaoHibernate;
import es.palomafp.aadd.inm.dao.hbm.PaisDaoHibernate;
import es.palomafp.aadd.inm.vo.Continente;
import es.palomafp.aadd.inm.vo.Pais;

/**
 *
 * GestorMapaMundi: Clase que accede a información de la BBDD MapaMundi.
 * 
 * @author Isidoro Nevares Martín - IES Virgen de la Paloma
 * @date 26 sept 2025
 */

public class GestorMapaMundi {

	public static void main(String[] args) {
		GestorMapaMundi gestor = new GestorMapaMundi();

		Scanner scanner = new Scanner(System.in); // Crear el scanner

		System.out.println("Introduce una opción de procesamiento sobre Mapa Mundi.");
		System.out.println("Opción 1: Consultar países del continente americao que empiezan por Sa");
		System.out.println("Opción 2: Añadir nuevo continente.");
		System.out.println("Opción 3: Actualizar el país con código 107. capital -> Capital City.");
		System.out.println("Opción 4: Eliminar el continente con código 02.");
		String opcion = scanner.nextLine(); // Leer una opción introducida.

		switch (opcion) {
		case "1":
			System.out.println("Opción 1: Consultar países del continente americano que empiezan por Sa");
			List<Pais> listaPaises = gestor.consultarPaisesAmericanosEmpiezanSa();
			for (Pais pais : listaPaises) {
				String infoPais = "%s (%d) pertenece al continente %s (%s)";
				infoPais = String.format(infoPais, pais.getNombrePais(), pais.getIdentificador(),
						pais.getContinente().getNombreContinente(), pais.getContinente().getCodigo());

				System.out.println(infoPais);
			}
			break;
		case "2":
			System.out.println("Opción 2: Añadir nuevo continente.");
			Continente continente = new Continente();
			continente.setCodigo("06");
			continente.setNombreContinente("Antártida");
			gestor.anyadirContinente(continente);
			break;
		case "3":
			System.out.println("Opción 3: Actualizar el país con código 107. capital -> Capital City.");
			gestor.actualizarPaisCodigo107();
			break;
		case "4":
			System.out.println("Opción 4: Eliminar el continente con código 02.");
			gestor.eliminarContinente("02");
			break;
		}

		scanner.close();
	}

	public List<Pais> consultarPaisesAmericanosEmpiezanSa() {
		List<Pais> listaPaises = null;

		IPaisDAO paisDAO = new PaisDaoHibernate();
		listaPaises = paisDAO.obtenerListaPaisesAmericanosEmpiezanSa();

		return listaPaises;
	}

	public void eliminarContinente(String codigo) {
		IContinenteDAO continenteDAO = new ContinenteDaoHibernate();
		continenteDAO.eliminarContinentePorCodigo(codigo);
	}

	public Pais actualizarPaisCodigo107() {
		Pais pais = null;
		int identificadorPais = 107;

		IPaisDAO paisDAO = new PaisDaoHibernate();
		pais = paisDAO.obtenerPaisPorID(identificadorPais);
		pais.setCapital("Capital City");
		paisDAO.actualizarPais(pais);

		pais = paisDAO.obtenerPaisPorID(identificadorPais);
		System.out.println(pais);
		return pais;
	}

	public void anyadirContinente(Continente continente) {
		IContinenteDAO continenteDAO = new ContinenteDaoHibernate();
		continenteDAO.anyadirContinente(continente);
		System.out.println("Se ha creado el continente: " + continente);

	}
	

}