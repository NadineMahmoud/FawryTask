package fawry.task;

public class ElectronicEngine implements Engine {
    private int speed=0;
    @Override
    public void increaseSpeed(){
        speed++;
        System.out.println("Electric Engine speed: "+ speed);
    }

    @Override
    public void decreaseSpeed() {
        if(speed>0) speed--;
        System.out.println("Electric Engine speed: "+speed);

    }
    @Override
    public void setSpeed(int speed) {
        this.speed=speed;
        System.out.println("Electric Engine set speed: "+speed);
    }
}
