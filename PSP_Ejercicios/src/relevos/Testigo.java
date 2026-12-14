package relevos;

/* Carrera de relevos. con hilos */
public class Testigo {

    /* Empieza en el corredor 1. */
    private int turno = 1;

    /* Devuelve el dorsal del corredor que tiene el turno */
    public int getTurno() {
        return turno;
    }

    /* Pasa el turno al siguiente corredor */
    public void avanzarTurno() {
        turno++;
    }
}


