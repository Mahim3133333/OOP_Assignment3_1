public class Car {

    protected double speed;
    protected double gasolineLevel;
    private String typeName;
    private double tankCapacity;
    private double targetSpeed;
    private boolean cruiseControl = false;

    public Car(String typeName) {
        this.typeName = typeName;
        speed = 0;
        gasolineLevel = 0;
        tankCapacity = 100;
    }

    public Car(String typeName, double tankCapacity, double speed) {
        this.typeName = typeName;
        this.tankCapacity = tankCapacity;
        this.speed = speed;
        gasolineLevel = 0;
    }

    public void accelerate() {
        if (gasolineLevel > 0) {
            speed += 10;
            gasolineLevel = Math.max(0, gasolineLevel - 1);
        } else {
            speed = 0;
        }
    }

    public void decelerate(int amount) {
        if (gasolineLevel > 0) {
            if (amount > 0) {
                speed = Math.max(0, speed - amount);
            }
        } else {
            speed = 0;
        }
    }

    public double getSpeed() {
        return speed;
    }

    public String getTypeName() {
        return typeName;
    }

    public void fillTank() {
        gasolineLevel = tankCapacity;
    }

    public double getGasolineLevel() {
        return gasolineLevel;
    }

    public boolean setTargetSpeed(double targetSpeed) {
        if (targetSpeed >= 30 && targetSpeed <= 120) {
            this.targetSpeed = targetSpeed;
            return true;
        }
        return false;
    }

    public double getTargetSpeed() {
        return targetSpeed;
    }

    public boolean turnOnCruiseControl() {
        cruiseControl = false;

        if (gasolineLevel <= 0 || targetSpeed < 30 || targetSpeed > 120) {
            return false;
        }

        while (speed < targetSpeed) {
            speed = Math.min(speed + 10, targetSpeed);
        }

        while (speed > targetSpeed) {
            speed = Math.max(speed - 10, targetSpeed);
        }

        cruiseControl = true;
        return true;
    }

    public void turnOffCruiseControl() {
        cruiseControl = false;
    }

    public boolean isCruiseControlOn() {
        return cruiseControl;
    }
}