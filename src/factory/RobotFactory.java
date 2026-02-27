package factory;

import model.Robot;

import java.util.function.Supplier;

public class RobotFactory {

    public static Robot createRobot(int id) {
        return new Robot(id);
    }

    public static Supplier<Robot> robotSupplier(int id) {
        return () -> new Robot(id);  // lambda
    }

    public static Supplier<Robot> robotConstructorReference(int id) {
        return () -> new Robot(id);  // can improve later
    }
}