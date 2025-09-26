package asssss;

public class ass1 {// Base Abstract Class
	abstract class SmartDevice {
	    String name;

	    SmartDevice(String name) {
	        this.name = name;
	    }

	    // Abstract methods
	    abstract void turnOn();
	    abstract void turnOff();
	}

	// Subclass 1: SmartLight
	class SmartLight extends SmartDevice {
	    SmartLight(String name) {
	        super(name);
	    }

	    @Override
	    void turnOn() {
	        System.out.println(name + ": Light is ON with warm brightness.");
	    }

	    @Override
	    void turnOff() {
	        System.out.println(name + ": Light is OFF.");
	    }
	}

	// Subclass 2: SmartThermostat
	class SmartThermostat extends SmartDevice {
	    SmartThermostat(String name) {
	        super(name);
	    }

	    @Override
	    void turnOn() {
	        System.out.println(name + ": Thermostat is ON and set to comfortable temperature.");
	    }

	    @Override
	    void turnOff() {
	        System.out.println(name + ": Thermostat is OFF.");
	    }
	}

	// Subclass 3: SmartSecurityCamera
	class SmartSecurityCamera extends SmartDevice {
	    SmartSecurityCamera(String name) {
	        super(name);
	    }

	    @Override
	    void turnOn() {
	        System.out.println(name + ": Security Camera is ON and recording.");
	    }

	    @Override
	    void turnOff() {
	        System.out.println(name + ": Security Camera is OFF.");
	    }
	}

	// Main Class
	public class SmartHomeDemo {
	    public static void main(String[] args) {
	        SmartLight light = new SmartLight("Living Room Light");
	        SmartThermostat thermostat = new SmartThermostat("Home Thermostat");
	        SmartSecurityCamera camera = new SmartSecurityCamera("Front Door Camera");

	        // Test Smart Devices
	        light.turnOn();
	        light.turnOff();

	        thermostat.turnOn();
	        thermostat.turnOff();

	        camera.turnOn();
	        camera.turnOff();
	    }
	}


}
