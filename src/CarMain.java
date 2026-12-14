public class CarMain {
    public static void main(String[] args) {

        Car car = new Car("Toyota");
        SportsCar sportsCar = new SportsCar("Ferrari");

        car.fillTank();
        sportsCar.fillTank();

        car.accelerate();
        sportsCar.accelerate();

        System.out.println("Normal car speed: " + car.getSpeed());
        System.out.println("Sports car speed: " + sportsCar.getSpeed());

        System.out.println("Normal car gasoline: "
                + car.getGasolineLevel());

        System.out.println("Sports car gasoline: "
                + sportsCar.getGasolineLevel());

        car.decelerate(5);
        sportsCar.decelerate(5);

        System.out.println("\nAfter deceleration:");

        System.out.println("Normal car speed: " + car.getSpeed());
        System.out.println("Sports car speed: " + sportsCar.getSpeed());
        Bus bus = new Bus("Volvo", 40);

        bus.passengerEnter();
        bus.passengerEnter();
        bus.passengerEnter();

        System.out.println("\nBus information:");
        System.out.println("Passengers: " + bus.getPassengers());

        bus.passengerExit();

        System.out.println("Passengers after exit: "
                + bus.getPassengers());

        bus.fillTank();
        bus.accelerate();

        System.out.println("Bus speed: " + bus.getSpeed());
    }
}