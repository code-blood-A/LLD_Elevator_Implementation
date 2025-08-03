import java.util.List;

public class InternalButtonDispatcher {
    List<ElevatorCar> elevatorCars;
    ElevatorController elevatorController;

    public InternalButtonDispatcher(List<ElevatorCar> elevatorCars, ElevatorController elevatorController) {
        this.elevatorCars = elevatorCars;
        this.elevatorController=elevatorController;
    }

    //this algo will find an elevator and submit the request to that elevator controller
    void submitRequest(int floor, Direction direction){


//        logic to find elevator

        ElevatorCar elevatorCar=new ElevatorCar();
        elevatorController.acceptNewRequest(elevatorCar, floor, direction);
    }
}
