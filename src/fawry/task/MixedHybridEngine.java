package fawry.task;

public class MixedHybridEngine implements Engine{
    private GasolineEngine gas = new GasolineEngine();
    private ElectronicEngine electric = new ElectronicEngine();

    private int speed =0;

    @Override
    public void increaseSpeed() {
        speed++;
        UpdateEngine();

    }

    @Override
    public void decreaseSpeed() {
        speed--;
        UpdateEngine();
    }

    @Override
    public void setSpeed(int speed) {
        this.speed=speed;
        UpdateEngine();
    }
    private void UpdateEngine() {
        if(speed<50){
            System.out.println("Electric mode");
            electric.setSpeed(speed);
        }else{
            System.out.println("Gas mode");
            gas.setSpeed(speed);
        }
    }
}
