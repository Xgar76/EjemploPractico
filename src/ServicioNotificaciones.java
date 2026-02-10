//Clase encargada de enviar notificaciones al estudiante.

public class ServicioNotificaciones {

    public void enviarCorreoBienvenida(Estudiante estudiante) {
        System.out.println("Correo enviado a " + estudiante.getCorreo() +" con la matrícula: " + estudiante.getMatricula());
    }
}