
    public class Main {
        public static void main(String[] args) {
            StudentDetails s = new StudentDetails();
            s.setName("Ummy Ttosct");
            s.setAge(19);
            s.setRegNo("240242406676");
            s.setGender('F');
            s.setYear("2026");
            s.setProgram("Computer Engineering");

            System.out.println("Name:" + s.getName());
            System.out.println("Age:" + s.getAge());
            System.out.println("RegNo:" + s.getRegNo());
            System.out.println("Year:" + s.getYear());
            System.out.println("Gender:" + s.getGender());
            System.out.println("Program:" + s.getProgram());

        }
}