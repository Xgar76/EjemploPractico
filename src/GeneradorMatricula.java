//Clase encargada de generar la matrícula única del estudiante.

public class GeneradorMatricula {

    public String generar() {
        return "UNI-" + (int)(Math.random() * 10000);
    }
}