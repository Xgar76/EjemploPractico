//Simular el guardado del estudiante en la base de datos.

public class EstudianteRepositorio {

    public void guardar(Estudiante estudiante) {
        System.out.println("Estudiante guardado en la base de datos:");
        System.out.println("Nombre: " + estudiante.getNombre());
        System.out.println("Correo: " + estudiante.getCorreo());
        System.out.println("Matrícula: " + estudiante.getMatricula());
    }
}