public class HospitalPublicoFactory implements HospitalFactory {

    @Override
    public Doctor crearDoctor() {
        return new DoctorPublico();
    }

    @Override
    public Enfermera crearEnfermera() {
        return new EnfermeraPublica();
    }
}



