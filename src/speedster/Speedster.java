package speedster;


public class Speedster {
        private String fullname;
        private String teamName;
        private  int maxSpeed;

        public void race(){
            System.out.println("surucu" + "  " + fullname + "  "  + maxSpeed +  " km/saat sürətlə yarışır! ");
        }

        public String getFullname() {
            return fullname;
        }

        public void setFullname(String fullname) {
            this.fullname = fullname;
        }

        public String getTeamName() {
            return teamName;
        }

        public void setTeamName(String teamName) {
            this.teamName = teamName;
        }

        public int getMaxSpeed() {
            return maxSpeed;
        }

        public void setMaxSpeed(int maxSpeed) {
            this.maxSpeed = maxSpeed;
        }

    @Override
    public String toString() {
        return "Speedster{" +
                "fullname='" + fullname + '\'' +
                ", teamName='" + teamName + '\'' +
                ", maxSpeed=" + maxSpeed +
                '}';
    }
}




