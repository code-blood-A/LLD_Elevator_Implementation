public class ElevatorCar {
    int elevator_id;
    int currentFloor;
    Direction direction;
    InternalButton internalButton;
    Status status;

    public ElevatorCar(int elevator_id, int currentFloor) {
        this.elevator_id = elevator_id;
        this.currentFloor = currentFloor;
        this.direction = Direction.UP; // default
        this.status = Status.IDLE;    // assume an enum exists
    }


    void move(int destinationFloor, Direction direction){
        System.out.println("lift moved from " + currentFloor + " to " + destinationFloor);
        currentFloor = destinationFloor;
        this.direction = direction;
        this.status = Status.MOVING;
    }
}
