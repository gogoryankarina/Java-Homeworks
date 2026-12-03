
package inheritance_homework;

public class Truck extends Car {

    private int capacity = 0;

    public Truck(int passengerCount, String engineType) {
        super(passengerCount, engineType);
    }

    public int getCapacity() {
        return capacity;
    }

    public void setCapacity(int capacity) {
        if (capacity < 0) {
            throw new IllegalArgumentException(
                    "Capacity cannot be negative"
            );
        }
        this.capacity = capacity;
    }
}
