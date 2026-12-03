
package inheritance_homework;

public class Main {

    public static void main(String[] args) {

        // Task 1
        System.out.println("TASK 1");

        Child child = new Child();
        child.showMessage();

        // Task 2
        System.out.println("\nTASK 2");

        SubClass subClass = new SubClass();
        subClass.printMessages();

        // Task 3
        System.out.println("\nTASK 3");

        Truck truck = new Truck(3, "D");

        System.out.println("Passenger count: "
                + truck.getPassengerCount());

        System.out.println("Engine type: "
                + truck.getEngineType());

        System.out.println("Capacity: "
                + truck.getCapacity());

        truck.setCapacity(5000);

        System.out.println("Updated capacity: "
                + truck.getCapacity());
    }
}
