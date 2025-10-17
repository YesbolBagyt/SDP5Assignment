public class GamificationDecorator extends CourseDecorator {
    public GamificationDecorator(Course course){
        super(course);
    }
    @Override
    public void deliverContent(){
        super.deliverContent();
        System.out.println("gamification enabled in this course");
    }
}
