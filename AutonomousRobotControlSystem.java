abstract class RobotModule {

    final int moduleId;
    RobotModule(int moduleId) {
        this.moduleId = moduleId;
    }

    void displayModuleId() {
        System.out.println("Module ID: " + moduleId);
    }

    abstract void initialize();
    abstract void executeOperation();
}

class Navigation extends RobotModule {
    Navigation(int id) {
        super(id);
    }

    @Override
    void initialize() {
        System.out.println("Navigation Module Initialized");
    }

    @Override
    void executeOperation() {
        System.out.println("Robot is navigating to the destination");
    }
}

class ObjectDetection extends RobotModule {

    ObjectDetection(int id) {
        super(id);
    }

    @Override
    void initialize() {
        System.out.println("Object Detection Module Initialized");
    }

    @Override
    void executeOperation() {
        System.out.println("Robot is detecting nearby objects");
    }
}

// Obstacle Avoidance Module
class ObstacleAvoidance extends RobotModule {

    ObstacleAvoidance(int id) {
        super(id);
    }

    @Override
    void initialize() {
        System.out.println("Obstacle Avoidance Module Initialized");
    }

    @Override
    void executeOperation() {
        System.out.println("Robot is avoiding obstacles");
    }
}

// Main Class
public class AutonomousRobotControlSystem {

    public static void main(String[] args) {

        RobotModule r1 = new Navigation(101);
        RobotModule r2 = new ObjectDetection(102);
        RobotModule r3 = new ObstacleAvoidance(103);
        System.out.println("---- NAVIGATION MODULE ----");
        r1.displayModuleId();
        r1.initialize();
        r1.executeOperation();
        System.out.println("\n---- OBJECT DETECTION MODULE ----");
        r2.displayModuleId();
        r2.initialize();
        r2.executeOperation();
        System.out.println("\n---- OBSTACLE AVOIDANCE MODULE ----");
        r3.displayModuleId();
        r3.initialize();
        r3.executeOperation();
    }
}
