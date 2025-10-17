public class StudentPortalFacade {
    public void enrollInCourse(Course course){
        System.out.println("student enrolled in course");
    }
    public void startLearning(Course course){
        System.out.println("starting course..");
        course.deliverContent();
    }
    public void completedCourse(Course course){
        System.out.println("course completed");
    }
}
