public class TextDelivery implements DeliveryMethod{
    @Override
    public void deliver(String courseName){
        System.out.println("delivering " + courseName + "via text modules");
    }
}
