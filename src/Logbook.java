import java.util.GregorianCalendar;
import java.util.Calendar;

/**
 * Clase Logbook: Gestiona una bitácora mensual utilizando la API de Java 
 * para el manejo de calendarios y fechas.
 */
public class Logbook {
    // Miembros de datos
    private int logMonth;
    private int logYear;
    private int[] entry = new int[31];
    private GregorianCalendar logCalendar;

    /**
     * Constructor: Inicializa la bitácora y configura el calendario interno.
     * @param month Mes (1-12)
     * @param year Año
     */

    /**
     * Constructor por defecto: 
     * Si no se proporcionan parámetros, asume el mes y año actuales.
     */
    public Logbook() {
        // Creamos una instancia temporal para obtener la fecha de hoy
        GregorianCalendar hoy = new GregorianCalendar();
        
        // Invocamos al constructor principal usando 'this'
        // Sumamos 1 al mes porque GregorianCalendar maneja 0-11
        this.logMonth=hoy.get(Calendar.MONTH) + 1;
        this.logYear=hoy.get(Calendar.YEAR);
        this.logCalendar = new GregorianCalendar(hoy.get(Calendar.YEAR), hoy.get(Calendar.MONTH) + 1, 1);
    }
    public Logbook(int month, int year) {
        // Validar mes (GregorianCalendar usa 0 para enero, restamos 1)
        if (month < 1 || month > 12) {
            throw new IllegalArgumentException("El mes debe estar entre 1 y 12.");
        }
        
        this.logMonth = month;
        this.logYear = year;
        // Se establece el día 1 por defecto para operaciones de consulta
        this.logCalendar = new GregorianCalendar(year, month - 1, 1);
    }

    /**
     * Almacena un valor para un día específico.
     * @param day Día del mes
     * @param value Valor a registrar
     */
    public void putEntry(int day, int value) {
        if (day < 1 || day > daysInMonth()) {
            throw new IndexOutOfBoundsException("Día no válido para el mes actual.");
        }
        this.entry[day - 1] = value;
    }

    /**
     * Recupera el valor de un día específico.
     * @param day Día del mes
     * @return El valor almacenado
     */
    public int getEntry(int day) {
        if (day < 1 || day > daysInMonth()) {
            throw new IndexOutOfBoundsException("Día no válido para el mes actual.");
        }
        return this.entry[day - 1];
    }

    public int month() {
        return this.logMonth;
    }

    public int year() {
        return this.logYear;
    }

    /**
     * Utiliza GregorianCalendar para obtener el máximo de días del mes.
     * @return Número de días (28, 29, 30 o 31)
     */
    public int daysInMonth() {
        return logCalendar.getActualMaximum(Calendar.DAY_OF_MONTH);
    }

    /**
     * Determina si el año actual de la bitácora es bisiesto.
     * @return true si es bisiesto, false en caso contrario.
     */
    private boolean leapYear() {
        return logCalendar.isLeapYear(this.logYear);
    }

    public static void main(String[] args)
    {
        Logbook Mes_ejemplo = new Logbook(1,2002);
        System.out.println("Mes Ejemplo Dias: " + Mes_ejemplo.daysInMonth());
        Logbook Mes_en_el_pasado = new Logbook(7,1998);
        System.out.println("Mes Pasado Dias: " + Mes_en_el_pasado.daysInMonth());
        Logbook Mes_en_futuro = new Logbook(12,2030);
        System.out.println("Mes futuro Dias: " + Mes_en_futuro.daysInMonth());
        Logbook Mes_actual = new Logbook();
        System.out.println("Mes Actual Dias: " + Mes_actual.daysInMonth());
        Logbook Febrero_no_bisiesto = new Logbook(2,2021);
        System.out.println("Febrero en no bisiesto Dias: " + Febrero_no_bisiesto.daysInMonth());
        Logbook Febrero_bisiesto = new Logbook(2,2020);
        System.out.println("Febrero en bisiesto Dias: " + Febrero_bisiesto.daysInMonth());

        //registro de entradas en dias 1 y 15 del mes
        Mes_ejemplo.putEntry(1, 100);
        System.out.println("Mes Ejemplo entrada dia 1 " + Mes_ejemplo.getEntry(1));
        Mes_ejemplo.putEntry(15, 200);
        System.out.println("Mes Ejemplo entrada dia 15 " + Mes_ejemplo.getEntry(15));
        //registro de entradas en el primer y ultimo dia del mes
        Mes_en_el_pasado.putEntry(1, 50);
        System.out.println("Mes Pasado entrada dia 1 " + Mes_en_el_pasado.getEntry(1));
        Mes_en_el_pasado.putEntry(Mes_en_el_pasado.daysInMonth(), 75);
        System.out.println("Mes Pasado entrada dia 1 " + Mes_en_el_pasado.getEntry(Mes_en_el_pasado.daysInMonth()));
        //registro de entradas para todos los viernes del mes
        GregorianCalendar Calendario = new GregorianCalendar(Mes_en_futuro.year(), Mes_en_futuro.month(), 1);
        for(int dia=1;dia<=Mes_en_futuro.daysInMonth()-1;dia++)
        {
            Calendario.set(Calendar.DAY_OF_MONTH, dia);
            // Verificamos si ese día es viernes (FRIDAY)
            if (Calendario.get(Calendar.DAY_OF_WEEK) == Calendar.FRIDAY) {
                Mes_en_futuro.putEntry(dia, 25);
                System.out.println("Mes futuro viernes en fecha " +dia+ ", Valor: " + Mes_en_futuro.getEntry(dia));
            }
        }
        
        //Actualizar la entrada para el primer dia
        Mes_ejemplo.putEntry(1, 300);
        System.out.println("Mes Ejemplo entrada dia 1 Actualizada: " + Mes_ejemplo.getEntry(1));
        Logbook mes_invalido = new Logbook(13,2021);

    }


}