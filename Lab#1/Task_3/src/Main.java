public class Main {
    public static void main(String[] args){

        String size ="S";

        switch (size){
            case "S":
                System.out.println("Розмір: Small");
                break;
            case "M":
                System.out.println("Розмір: Medium");
                break;
            case "L":
                System.out.println("Розмір: Large");
                break;
            default:
            System.out.println("Невідомий розмір");
        }
    }
}