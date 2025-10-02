package Innovator;

public class Innovator {
    private String fullname;
    private int yearsExperience;
    private String currentProject;

    public void innovate() {
        System.out.println(fullname + currentProject + "   uzerinde yenilik edir! " );
    }

    public Innovator(String fullname, int yearsExperience, String currentProject) {
        this.fullname = fullname;
        this.yearsExperience = yearsExperience;
        this.currentProject = currentProject;
    }

    public String getFullname() {
        return fullname;
    }

    public int getYearsExperience() {
        return yearsExperience;
    }

    public String getCurrentProject() {
        return currentProject;
    }

    @Override
    public String toString() {
        return "Innovator{" +
                "fullname='" + fullname + '\'' +
                ", yearsExperience=" + yearsExperience +
                ", currentProject='" + currentProject + '\'' +
                '}';
    }


}

