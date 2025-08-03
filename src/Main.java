import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        ElevatorCar e1 = new ElevatorCar(1, 0);
        ElevatorController controller = new ElevatorController();

        List<ElevatorCar> elevatorCarList=new ArrayList<>();
        InternalButtonDispatcher dispatcher = new InternalButtonDispatcher(elevatorCarList,controller);

        InternalButton internalButton = new InternalButton(dispatcher);
        internalButton.pressButton(5, Direction.UP);
    }
}