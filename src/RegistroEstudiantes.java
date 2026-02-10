//Calse en la que se registra todo pero no se ejecuta
public class RegistroEstudiantes {

    private EstudianteValidador validador = new EstudianteValidador();
    private GeneradorMatricula generador = new GeneradorMatricula();
    private EstudianteRepositorio repositorio = new EstudianteRepositorio();
    private ServicioNotificaciones notificaciones = new ServicioNotificaciones();

    public void registrar(Estudiante estudiante) {

        validador.validar(estudiante);

        String matricula = generador.generar();
        estudiante.setMatricula(matricula);

        repositorio.guardar(estudiante);

        notificaciones.enviarCorreoBienvenida(estudiante);
    }
}