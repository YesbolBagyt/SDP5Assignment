public class VideoDelivery implements DeliveryMethod{
    @Override
    public void deliver(String courseName){
        System.out.println("delivering " + courseName + "via video lessons");
    }
}
