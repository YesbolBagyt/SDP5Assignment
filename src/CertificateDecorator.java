public class CertificateDecorator extends CourseDecorator {
    public CertificateDecorator(Course course){
        super(course);
    }
    @Override
    public void deliverContent(){
        super.deliverContent();
        System.out.println("certificate granted after completion");
    }
}
