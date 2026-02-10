//Clase encargada de validar los datos del estudiante.

public class EstudianteValidador {

    public void validar(Estudiante estudiante) {

        if (estudiante.getNombre() == null || estudiante.getNombre().isEmpty()) {
            throw new IllegalArgumentException("El nombre no puede estar vacío");
        }

        if (!estudiante.getCorreo().contains("@")) {
            throw new IllegalArgumentException("El correo electrónico es inválido");
        }
    }
}