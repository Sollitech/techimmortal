public class PupilGradeTest {
    public static void main(String[] args) {
        PupilGrade pupil1 = new PupilGrade("Thomas Eddison", 85.5);
        PupilGrade pupil2 = new PupilGrade("James Park", 75);

        System.out.printf("%s letter grade is: %s%n", pupil1.getName(), pupil1.getLetterAverage());
        System.out.printf("%s letter grade is: %s%n", pupil2.getName(), pupil2.getLetterAverage());
    }
}
