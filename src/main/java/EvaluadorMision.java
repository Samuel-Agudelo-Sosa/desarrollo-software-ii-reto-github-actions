import java.util.List;

/** Evalúa las reglas de carga de una misión. */


public class EvaluadorMision {
    // Recibe una misión y deberá devolver true si cabe o false si supera la capacidad.
    // Los datos inválidos deberán generar IllegalArgumentException: revisen el enunciado.
    public boolean puedeDespegar(Mision mision) {
        // RETO: validar capacidad y pesos, sumar cargas y comprobar el límite.
        // Esta excepción anuncia que la regla todavía no está implementada.
        // Reemplácenla al desarrollar la solución; no es un error de instalación.
        if (mision == null) {
            throw new IllegalArgumentException("La misión no puede ser nula");
        }

        int capacidad = mision.capacidadKg();
        List<Integer> cargas = mision.cargasKg();

        if (capacidad <= 0) { 
            throw new IllegalArgumentException("Capacidad inválida");
        }

        long totalKg = 0L;
        for (int peso : cargas) {
            if (peso < 0) {
                throw new IllegalArgumentException("Peso de carga inválido");
            }
            totalKg += peso;
        }

        return totalKg <= capacidad;
    }
}
