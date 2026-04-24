package fawry.task;

public class CarFactory {
    public static Car createcar(String type) {
        if (type.equalsIgnoreCase("gas")) {
            return new Car(new GasolineEngine());
        } else if (type.equalsIgnoreCase("electric")) {
            return new Car(new ElectronicEngine());
        } else if (type.equalsIgnoreCase("hybrid")) {
            return new Car(new MixedHybridEngine());
        }

        return null;

    }
    public static void replaceEngine(Car car, Engine engine){
        car.setEngine(engine);
    }
}
