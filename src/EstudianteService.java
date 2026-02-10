public class EstudianteService {

    public void registrarEstudiante(String nombre, String correo) {

        // Validar datos
        if (nombre == null || nombre.isEmpty()) {
            throw new IllegalArgumentException("El nombre no puede estar vacío");
        }
        if (!correo.contains("@")) {
            throw new IllegalArgumentException("Correo inválido");
        }

        // Generar matrícula
        String matricula = "UNI-" + (int)(Math.random() * 10000);

        // Guardar en BD segun
        System.out.println("Estudiante guardado en la base de datos: " + nombre + ", Matrícula: " + matricula);

        // Enviar correo
        System.out.println("Correo enviado a " + correo + " con la matrícula: " + matricula);
    }
}