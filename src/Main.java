public class Main {
    public static void main(String[] args) {

        Estudiante estudiante = new Estudiante("Victor García", "24031371@itcelaya.edu.mx");

        RegistroEstudiantes registro = new RegistroEstudiantes();
        registro.registrar(estudiante);
    }
}