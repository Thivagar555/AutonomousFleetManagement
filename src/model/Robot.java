package model;

public class Robot {

    private int id;
    private int positionX;
    private int positionY;
    private double batteryLevel;
    private RobotStatus status;
    private Task currentTask;

    public Robot(int id) {
        this.id = id;
        this.positionX = 0;
        this.positionY = 0;
        this.batteryLevel = 100.0;
        this.status = RobotStatus.IDLE;
    }
    public boolean isAvailable() {
        return status == RobotStatus.IDLE;
    }

    public void assignTask(Task task) {
        this.currentTask = task;
        this.status = RobotStatus.BUSY;
    }

    public void completeTask() {
        this.currentTask = null;
        this.status = RobotStatus.IDLE;
    }

    // getters & setters


    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getPositionX() {
        return positionX;
    }

    public void setPositionX(int positionX) {
        this.positionX = positionX;
    }

    public int getPositionY() {
        return positionY;
    }

    public void setPositionY(int positionY) {
        this.positionY = positionY;
    }

    public double getBatteryLevel() {
        return batteryLevel;
    }

    public void setBatteryLevel(double batteryLevel) {
        this.batteryLevel = batteryLevel;
    }

    public RobotStatus getStatus() {
        return status;
    }

    public void setStatus(RobotStatus status) {
        this.status = status;
    }

    public Task getCurrentTask() {
        return currentTask;
    }

    public void setCurrentTask(Task currentTask) {
        this.currentTask = currentTask;
    }


}
