public class Bus extends Car {

    private int passengers;
    private int capacity;

    public Bus(String typeName, int capacity) {
        super(typeName);
        this.capacity = capacity;
        passengers = 0;
    }

    public void passengerEnter() {
        if (passengers < capacity) {
            passengers++;
        }
    }

    public void passengerExit() {
        if (passengers > 0) {
            passengers--;
        }
    }

    public int getPassengers() {
        return passengers;
    }
}