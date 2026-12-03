package inheritance_homework;

public class Car {

    private int passengerCount;
    private String engineType;

    public Car(int passengerCount, String engineType) {
        setPassengerCount(passengerCount);
        setEngineType(engineType);
    }

    public int getPassengerCount() {
        return passengerCount;
    }

    public void setPassengerCount(int passengerCount) {
        if (passengerCount < 2) {
            throw new IllegalArgumentException(
                    "Passenger count cannot be less than 2"
            );
        }
        this.passengerCount = passengerCount;
    }

    public String getEngineType() {
        return engineType;
    }

    public void setEngineType(String engineType) {
        if (engineType == null || !engineType.matches("[a-zA-Z]")) {
            throw new IllegalArgumentException(
                    "Engine type must be one English letter"
            );
        }
        this.engineType = engineType;
    }
}
