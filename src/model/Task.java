package model;

public class Task {

    private int id;
    private int sourceX;
    private int sourceY;
    private int destX;
    private int destY;
    private TaskPriority priority;
    private TaskStatus status;

    public Task(int id, int sx, int sy, int dx, int dy, TaskPriority priority) {
        this.id = id;
        this.sourceX = sx;
        this.sourceY = sy;
        this.destX = dx;
        this.destY = dy;
        this.priority = priority;
        this.status = TaskStatus.PENDING;
    }

    // getters & setters

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getSourceX() {
        return sourceX;
    }

    public void setSourceX(int sourceX) {
        this.sourceX = sourceX;
    }

    public int getSourceY() {
        return sourceY;
    }

    public void setSourceY(int sourceY) {
        this.sourceY = sourceY;
    }

    public int getDestX() {
        return destX;
    }

    public void setDestX(int destX) {
        this.destX = destX;
    }

    public int getDestY() {
        return destY;
    }

    public void setDestY(int destY) {
        this.destY = destY;
    }

    public TaskPriority getPriority() {
        return priority;
    }

    public void setPriority(TaskPriority priority) {
        this.priority = priority;
    }

    public TaskStatus getStatus() {
        return status;
    }

    public void setStatus(TaskStatus status) {
        this.status = status;
    }
}