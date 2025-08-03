public class ElevatorController {
    ElevatorCar elevatorCar;

    public ElevatorController(ElevatorCar elevatorCar){
        this.elevatorCar = elevatorCar;
    }

    void acceptNewRequest(int elevator_id, int floor, Direction direction){
        System.out.println("Request accepted for floor: " + floor + ", direction: " + direction);
        elevatorCar.move(floor, direction);
    }

}
