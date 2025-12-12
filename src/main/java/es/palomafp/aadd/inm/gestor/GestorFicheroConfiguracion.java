package es.palomafp.aadd.inm.gestor;

import java.util.Properties;

/**
 *
 * GestorFicheroConfiguracion: Clase que se encarga de gestionar el fichero de configuración.
 * 
 * 
 * @author Isidoro Nevares Martín - IES Virgen de la Paloma
 * @date 31 oct 2025
 */
public class GestorFicheroConfiguracion {
	private static final String RUTA_FICHERO_CONFIGURACION = "config/conf.properties";
	private static Properties propiedades;
	
	private GestorFicheroConfiguracion() {
		// Constructor privado para evitar instanciación
	}
	static {
		propiedades= new Properties();
		try {
			// Fichero que está en el classpath
			propiedades.load(GestorFicheroConfiguracion.class.getClassLoader().getResourceAsStream(RUTA_FICHERO_CONFIGURACION));
			
			// Fichero con ruta relativa al proyecto
//			propiedades.load(new FileInputStream(RUTA_FICHERO_CONFIGURACION));
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	public static String getValorDeConfiguracion(String clave) {
		String valor = null;
		valor = propiedades.getProperty(clave);
		return valor;
	}
}
