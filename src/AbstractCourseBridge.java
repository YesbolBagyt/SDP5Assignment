public abstract class AbstractCourseBridge {
    protected DeliveryMethod deliveryMethod;
    public AbstractCourseBridge(DeliveryMethod deliveryMethod){
        this.deliveryMethod = deliveryMethod;
    }

    public abstract void deliverCourse();
}
