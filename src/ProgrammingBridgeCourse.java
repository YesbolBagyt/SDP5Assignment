public class ProgrammingBridgeCourse extends AbstractCourseBridge{
    public ProgrammingBridgeCourse(DeliveryMethod deliveryMethod) {
        super(deliveryMethod);
    }

    @Override
    public void deliverCourse(){
        deliveryMethod.deliver("programming course");
    }
}
