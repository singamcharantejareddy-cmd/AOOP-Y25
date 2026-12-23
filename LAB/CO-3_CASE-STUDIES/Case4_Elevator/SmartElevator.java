
import java.util.*;
import java.util.function.*;

enum ElevatorState {
    IDLE, MOVING, DOOR_OPEN, EMERGENCY, MAINTENANCE
}

// Strategy
interface MovementStrategy {
    void move(int floor);
}

class NormalMovement implements MovementStrategy {
    public void move(int floor) {
        System.out.println("Elevator moving to floor " + floor);
    }
}

class Elevator {
    private ElevatorState state = ElevatorState.IDLE;
    private MovementStrategy strategy;

    Elevator(MovementStrategy strategy) {
        this.strategy = strategy;
    }

    void requestFloor(int floor) {
        if (state == ElevatorState.EMERGENCY ||
            state == ElevatorState.MAINTENANCE) {
            System.out.println("Elevator cannot move");
            return;
        }

        state = ElevatorState.MOVING;
        strategy.move(floor);
        state = ElevatorState.DOOR_OPEN;
        System.out.println("Door opened at floor " + floor);
        state = ElevatorState.IDLE;
    }

    void emergencyStop() {
        state = ElevatorState.EMERGENCY;
        System.out.println("Emergency Stop Activated");
    }

    void resume() {
        state = ElevatorState.IDLE;
        System.out.println("Elevator resumed");
    }

    ElevatorState getState() {
        return state;
    }
}

// Observer
interface ElevatorObserver {
    void notifyEvent(String event);
}

class PassengerNotifier implements ElevatorObserver {
    public void notifyEvent(String event) {
        System.out.println("Notification: " + event);
    }
}

// Command
interface ElevatorCommand {
    void execute();
}

class FloorCommand implements ElevatorCommand {
    private Elevator elevator;
    private int floor;

    FloorCommand(Elevator elevator, int floor) {
        this.elevator = elevator;
        this.floor = floor;
    }

    public void execute() {
        elevator.requestFloor(floor);
    }
}

// Functional interface
interface ElevatorOperation {
    void operate(Elevator elevator);
}

public class SmartElevator {
    public static void main(String[] args) {
        Elevator elevator = new Elevator(new NormalMovement());

        ElevatorObserver observer = new PassengerNotifier();
        observer.notifyEvent("Floor 3 requested");

        ElevatorCommand command = new FloorCommand(elevator, 3);
        command.execute();

        elevator.emergencyStop();
        observer.notifyEvent("Emergency detected");

        elevator.requestFloor(5);
        elevator.resume();

        ElevatorOperation operation =
                e -> e.requestFloor(2);

        operation.operate(elevator);

        Predicate<Integer> validFloor = floor -> floor > 0;
        Function<Integer, String> floorName =
                floor -> "Floor " + floor;
        Consumer<String> display =
                message -> System.out.println(message);
        Supplier<String> status =
                () -> "Elevator ready";

        if (validFloor.test(2))
            display.accept(floorName.apply(2));

        System.out.println(status.get());

        List<Integer> requests =
                Arrays.asList(1, 3, 5, 2, 4);

        requests.stream()
                .filter(validFloor)
                .sorted()
                .forEach(floor ->
                        System.out.println("Request: " + floor));
    }
}
