package Nivel4_Lectura_Archivos;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

/**
 * ============================================
 * EJERCICIO 40: CSV CON CAMPOS OPCIONALES (sentinel "-")
 * ============================================
 *
 * OBJETIVO: Parsear CSV donde algunos campos son "-" indicando ausencia.
 *           Manejar tipos numéricos opcionales y banderas booleanas.
 *
 * ARCHIVO: data/empleados.txt
 *   Formato: id;nombre;sueldo;areaPrincipal;areaSecundaria
 *   "-" en sueldo → sueldo desconocido (representar como -1.0)
 *   "-" en area    → área no asignada (representar como null o "")
 *
 * INSTRUCCIONES:
 * 1. EmpleadoCSV:
 *    - id (String), nombre (String), sueldo (double), areaPrincipal (String), areaSecundaria (String)
 *    - sueldo = -1.0 cuando el archivo trae "-"
 *    - areaPrincipal/Secundaria = "" cuando viene "-"
 *    - constructor + getters
 *    - tieneSueldoConocido(): sueldo >= 0
 *    - tieneArea(String area): areaPrincipal == area OR areaSecundaria == area
 *    - toString(): "id - nombre [areaP/areaS] sueldo=X" (X="?" si desconocido)
 *
 * 2. Métodos estáticos en Main:
 *    leerEmpleados(String ruta) throws FileNotFoundException:
 *      Retorna EmpleadoCSV[] usando arreglo fijo de tamaño 50 + cantidad real al final
 *      (recorta antes de retornar usando Arrays.copyOf O retorna [] de tamaño exacto).
 *
 *    parseDouble(String s): "-" → -1.0, sino Double.parseDouble
 *    parseString(String s): "-" → "", sino s
 *
 * 3. En el main:
 *    - Leer data/empleados.txt
 *    - Imprimir cada empleado
 *    - Imprimir promedio de sueldo SOLO de los conocidos
 *    - Imprimir cantidad con area "ING" (en cualquiera de los dos campos)
 *
 * Datos esperados (con archivo provisto):
 *   E001 Ana Lopez 1200000 [ING/-]
 *   E002 Pedro Soto 800000 [-/COMERCIO]
 *   E003 Luis Diaz 1500000 [ING/COMERCIO]
 *   E004 Marta Vega ?      [-/-]
 *   E005 Jose Ruiz 2000000 [ADM/-]
 *
 *   Promedio conocidos: (1200000+800000+1500000+2000000)/4 = 1375000.0
 *   Con area ING: 2 (E001, E003)
 *
 * SALIDA ESPERADA:
 * E001 - Ana Lopez [ING/] sueldo=1200000.0
 * E002 - Pedro Soto [/COMERCIO] sueldo=800000.0
 * E003 - Luis Diaz [ING/COMERCIO] sueldo=1500000.0
 * E004 - Marta Vega [/] sueldo=?
 * E005 - Jose Ruiz [ADM/] sueldo=2000000.0
 * Promedio conocidos: 1375000.0
 * Con ING: 2
 */

public class Ejercicio40_CSVConOpcionales {

    public static void main(String[] args) throws FileNotFoundException {
        // TODO: leer
        // TODO: imprimir lista
        // TODO: promedio conocidos
        // TODO: contar con area ING
    }

    // TODO: leerEmpleados(String ruta)

    // TODO: parseDouble(String) y parseString(String)
}

class EmpleadoCSV {
    // TODO
}
