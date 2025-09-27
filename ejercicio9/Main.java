package ejercicio9;

public class Main {
    public static void main(String[] args) {
        Paciente p = new Paciente("Lucía Fernández", "OSDE 310");
        Profesional pr = new Profesional("Dr. Martín Ruiz", "Cardiología");

        CitaMedica cita = new CitaMedica("2025-10-02", "09:30", p, pr);

        System.out.println(cita);
        System.out.println("Paciente de la cita: " + cita.getPaciente().getNombre());
        System.out.println("Profesional de la cita: " + cita.getProfesional().getNombre());
    }
}
