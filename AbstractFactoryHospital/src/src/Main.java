public class Main {

    public static void main(String[] args) {

        HospitalFactory factory = new HospitalPublicoFactory();

        Doctor doctor = factory.crearDoctor();
        Enfermera enfermera = factory.crearEnfermera();

        doctor.atenderPaciente();
        enfermera.asistir();
    }
}