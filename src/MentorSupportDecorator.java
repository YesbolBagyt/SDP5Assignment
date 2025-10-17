public class MentorSupportDecorator extends CourseDecorator{
    public MentorSupportDecorator(Course course){
        super(course);
    }
    @Override
    public void deliverContent(){
        super.deliverContent();
        System.out.println("personal mentor support added");
    }
}
