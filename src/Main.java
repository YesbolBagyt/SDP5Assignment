public class Main {
    public static void main(String[] args) {
        StudentPortalFacade portal = new StudentPortalFacade();

        Course mathCourse = new MathCourse();
        mathCourse = new CertificateDecorator(mathCourse);
        mathCourse = new MentorSupportDecorator(mathCourse);
        portal.enrollInCourse(mathCourse);
        portal.startLearning(mathCourse);
        portal.completedCourse(mathCourse);
        System.out.println();

        Course programmingCourse = new ProgrammingCourse();
        programmingCourse = new GamificationDecorator(programmingCourse);

        portal.enrollInCourse(programmingCourse);
        portal.startLearning(programmingCourse);
        portal.completedCourse(programmingCourse);
        System.out.println();

        AbstractCourseBridge videoMath = new MathBridgeCourse(new VideoDelivery());
        videoMath.deliverCourse();

        AbstractCourseBridge textProgramming = new ProgrammingBridgeCourse(new TextDelivery());
        textProgramming.deliverCourse();

    }
}
