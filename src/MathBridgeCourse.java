public class MathBridgeCourse extends AbstractCourseBridge{
    public MathBridgeCourse(DeliveryMethod deliveryMethod){
        super(deliveryMethod);
    }
    @Override
    public void deliverCourse(){
        deliveryMethod.deliver("math course");
    }
}
