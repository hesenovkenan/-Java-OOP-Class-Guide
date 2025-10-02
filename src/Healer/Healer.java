package Healer;

public class Healer {
    private String fullname;
    private String specialty;
    private int patientsTreated;

    public void treat() {
        System.out.println("dr" + " " + fullname + " " + patientsTreated + " xesteni mualice edir ");

    }

    public Healer(String fullname, String specialty, int patientsTreated) {
        this.fullname = fullname;
        this.specialty = specialty;
        this.patientsTreated = patientsTreated;

    }

    public String getFullname() {
        return fullname;
    }

    public String getSpecialty() {
        return specialty;
    }

    public int getPatientsTreated() {
        return patientsTreated;
    }

    @Override
    public String toString() {
        return "Healer{" +
                "fullname='" + fullname + '\'' +
                ", specialty='" + specialty + '\'' +
                ", patientsTreated=" + patientsTreated +
                '}';
    }

}
