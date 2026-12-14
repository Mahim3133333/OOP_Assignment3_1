public class SportsCar extends Car {

    public SportsCar(String typeName) {
        super(typeName);
    }

    @Override
    public void accelerate() {
        if (gasolineLevel > 0) {
            speed += 20;
            gasolineLevel = Math.max(0, gasolineLevel - 2);
        } else {
            speed = 0;
        }
    }

    @Override
    public void decelerate(int amount) {
        super.decelerate(amount * 2);
    }
}