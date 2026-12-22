abstract class Device {
    final int deviceId;
    Device(int deviceId) {
        this.deviceId = deviceId;
    }
    void displayDeviceId() {
        System.out.println("Device ID: " + deviceId);
    }
    abstract void switchOn();
    abstract void switchOff();
}

class Light extends Device {
    Light(int id) {
        super(id);
    }

    @Override
    void switchOn() {
        System.out.println("Light is switched ON");
        System.out.println("Light is glowing");
    }

    @Override
    void switchOff() {
        System.out.println("Light is switched OFF");
    }
}

class Fan extends Device {
    Fan(int id) {
        super(id);
    }

    @Override
    void switchOn() {
        System.out.println("Fan is switched ON");
        System.out.println("Fan is rotating");
    }

    @Override
    void switchOff() {
        System.out.println("Fan is switched OFF");
    }
}

class AirConditioner extends Device {

    AirConditioner(int id) {
        super(id);
    }

    @Override
    void switchOn() {
        System.out.println("Air Conditioner is switched ON");
        System.out.println("Cooling started");
    }

    @Override
    void switchOff() {
        System.out.println("Air Conditioner is switched OFF");
    }
}

public class SmartHomeAutomation {

    public static void main(String[] args) {
        Device d1 = new Light(101);
        Device d2 = new Fan(102);
        Device d3 = new AirConditioner(103);
        System.out.println("---- LIGHT ----");
        d1.displayDeviceId();
        d1.switchOn();
        d1.switchOff();
        System.out.println("\n---- FAN ----");
        d2.displayDeviceId();
        d2.switchOn();
        d2.switchOff();
        System.out.println("\n---- AIR CONDITIONER ----");
        d3.displayDeviceId();
        d3.switchOn();
        d3.switchOff();
    }
}
