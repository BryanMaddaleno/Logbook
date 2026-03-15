/**
 * Clase Logbook: TDA para gestionar una bitácora mensual de datos enteros.
 * Permite registrar y recuperar valores asociados a los días de un mes específico.
 */
public class Logbook {
    // Miembros de datos
    private int logMonth;      // Mes de la bitácora
    private int logYear;       // Año de la bitácora
    private int[] entry = new int[31]; // Entradas (inicializadas en 0)
    
    /**
     * Constructor: Crea una bitácora para un mes y año específicos.
     * @param month Mes (1-12)
     * @param year Año (ej. 2024)
     */
    public Logbook(int month, int year) {
        if (month < 1 || month > 12) {
            throw new IllegalArgumentException("Mes inválido: " + month);
        }
        this.logMonth = month;
        this.logYear = year;
        // El arreglo 'entry' ya se inicializa con ceros por defecto en Java.
    }

    // Operaciones de marcado
    public void putEntry(int day, int value) {
        if (day < 1 || day > daysInMonth()) {
            throw new IndexOutOfBoundsException("Día inválido para este mes.");
        }
        this.entry[day - 1] = value;
    }

    public int getEntry(int day) {
        if (day < 1 || day > daysInMonth()) {
            throw new IndexOutOfBoundsException("Día inválido para este mes.");
        }
        return this.entry[day - 1];
    }

    // Métodos generales
    public int month() {
        return this.logMonth;
    }

    public int year() {
        return this.logYear;
    }

    /**
     * Calcula el número de días del mes configurado.
     * @return 28, 29, 30 o 31 según corresponda.
     */
    public int daysInMonth() {
        switch (this.logMonth) {
            case 4: case 6: case 9: case 11:
                return 30;
            case 2:
                return leapYear() ? 29 : 28;
            default:
                return 31;
        }
    }

    // Método facilitador
    private boolean leapYear() {
        // Un año es bisiesto si es divisible por 4 pero no por 100, 
        // a menos que sea divisible por 400.
        return (logYear % 4 == 0 && logYear % 100 != 0) || (logYear % 400 == 0);
    }
}