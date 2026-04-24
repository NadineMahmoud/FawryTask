import fawry.task.Car;
import fawry.task.CarFactory;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Car car = CarFactory.createcar("hybrid");
        car.start();

        car.accelerate();
        car.accelerate();
        car.accelerate();

        car.brake();
        car.stop();

        System.out.println("Replacing engine");

        car.start();
        car.accelerate();
    }



}