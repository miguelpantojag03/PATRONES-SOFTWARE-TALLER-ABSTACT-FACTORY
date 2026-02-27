public class HospitalPrivadoFactory implements HospitalFactory {

    @Override
    public Doctor crearDoctor() {
        return new DoctorPrivado();
    }

    @Override
    public Enfermera crearEnfermera() {
        return new EnfermeraPrivada();
    }
}
