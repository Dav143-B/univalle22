package estudiante.univalle22.run;

import org.openxava.util.*;

/**
 * Ejecuta esta clase para arrancar la aplicación.
 *
 * Con OpenXava Studio/Eclipse: Botón derecho del ratón > Run As > Java Application
 */

public class univalle22 {

	public static void main(String[] args) throws Exception {
		//DBServer.start("univalle22-db"); // Para usar tu propia base de datos comenta esta línea y configura src/main/webapp/META-INF/context.xml
		AppServer.run("univalle22"); // Usa AppServer.run("") para funcionar en el contexto raíz
	}

}
