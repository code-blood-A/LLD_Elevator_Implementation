public class InternalButton {
    InternalButtonDispatcher internalButtonDispatcher;

    public InternalButton(InternalButtonDispatcher internalButtonDispatcher){
        this.internalButtonDispatcher = internalButtonDispatcher;
    }
    void pressButton(int floorNumber, Direction direction){
        internalButtonDispatcher.submitRequest(floorNumber, direction);
    }
}
