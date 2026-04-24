package fawry.task;

public class Car {
    private Engine engine;
    private int speed;

    public Car(Engine engine){
        this.engine =engine;
    }
    public void start(){
        speed =0;
        engine.setSpeed(speed);
        System.out.println("Car started");
    }
    public void stop(){
        if(speed==0){
            engine.setSpeed(0);
            System.out.println("Car stopped");
        }else{
            System.out.println("You may stop the car first");
        }
    }
    public void accelerate(){
        if(speed <200){
            speed +=20;
            if(speed>200) speed=200;

            engine.setSpeed(speed);
            engine.increaseSpeed();
            System.out.println("Car speed: "+speed);
        }
    }
    public void brake(){
        if (speed >0){
            speed-=20;
            if (speed <0) speed=0;

            engine.setSpeed(speed);
            engine.decreaseSpeed();
            System.out.println("Car speed: "+speed);
        }
    }
    public void setEngine(Engine engine){
        this.engine=engine;
        System.out.println("Engine replaced!");
    }
}
