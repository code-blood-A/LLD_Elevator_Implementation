import java.util.List;

public class InternalButtonDispatcher {
    List<ElevatorController> elevatorControllerList;

    public InternalButtonDispatcher(List<ElevatorController> elevatorControllerList) {
        this.elevatorControllerList = elevatorControllerList;
    }

    //this algo will find an elevator and submit the request to that elevator controller
    void submitRequest(int floor, Direction direction){
        int elevator_id = 1;
        elevatorControllerList.get(0).acceptNewRequest(elevator_id, floor, direction);
    }
}
