public class Driver {
    public static void main(String[] args) {
        Subject[] subjects = new Subject[6];

        Maths m1 = new Maths();
        m1.setTutor("D. Sharma");
        m1.setRoom("Room 101");
        subjects[0] = m1;

        subjects[1] = new Art("Salvador Dali", "Studio 2");
        subjects[2] = new Physics("M. Curie", "Lab 3");
        subjects[3] = new History("R. Thapa", "Room 204");
        subjects[4] = new Languages("S. Rai", null);
        subjects[5] = new Geography(null, "Room 7");

        for (Subject s : subjects) {
            try {
                System.out.println(s.getName() + " (" + s.getDescription() + ")"
                        + ", credit " + s.getCredit()
                        + ", tutor " + s.getTutor()
                        + ", room " + s.getRoom());
            } catch (SubjectException e) {
                System.out.println("Problem: " + e.getMessage());
            }
        }
    }
}
