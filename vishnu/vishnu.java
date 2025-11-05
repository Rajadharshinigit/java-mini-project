// Elderly Care Alert System
// Demonstrates OOP Concepts: Encapsulation, Inheritance, Polymorphism, Object Communication

import java.util.*;

class Patient {
    private String name;
    private int age;

    // Constructor
    public Patient(String name, int age) {
        this.name = name;
        this.age = age;
    }

    // Getters
    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }
}

// Base Class - Sensor
abstract class Sensor {
    private String sensorType;
    private double reading;

    public Sensor(String sensorType) {
        this.sensorType = sensorType;
    }

    public void setReading(double reading) {
        this.reading = reading;
    }

    public double getReading() {
        return reading;
    }

    public String getSensorType() {
        return sensorType;
    }

    // Abstract method to check if reading is abnormal
    public abstract boolean isAbnormal();

    public abstract String getStatusMessage();
}

// Derived Class - Heart Rate Sensor
class HeartRateSensor extends Sensor {
    public HeartRateSensor() {
        super("Heart Rate Sensor");
    }

    @Override
    public boolean isAbnormal() {
        return (getReading() < 60 || getReading() > 100);
    }

    @Override
    public String getStatusMessage() {
        return "Heart Rate: " + getReading() + " bpm";
    }
}

// Derived Class - Temperature Sensor
class TemperatureSensor extends Sensor {
    public TemperatureSensor() {
        super("Body Temperature Sensor");
    }

    @Override
    public boolean isAbnormal() {
        return (getReading() < 36.0 || getReading() > 37.5);
    }

    @Override
    public String getStatusMessage() {
        return "Body Temperature: " + getReading() + " °C";
    }
}

// Derived Class - Blood Pressure Sensor
class BloodPressureSensor extends Sensor {
    public BloodPressureSensor() {
        super("Blood Pressure Sensor");
    }

    @Override
    public boolean isAbnormal() {
        return (getReading() < 90 || getReading() > 140);
    }

    @Override
    public String getStatusMessage() {
        return "Blood Pressure: " + getReading() + " mmHg";
    }
}

// Class responsible for sending alerts
class AlertSystem {
    public void sendAlert(Patient patient, String message) {
        System.out.println("🚨 ALERT for " + patient.getName() + ": " + message);
    }
}

// HealthMonitor communicates between sensors and alert system
class HealthMonitor {
    private Sensor[] sensors;
    private AlertSystem alertSystem;
    private Patient patient;

    public HealthMonitor(Patient patient, Sensor[] sensors, AlertSystem alertSystem) {
        this.patient = patient;
        this.sensors = sensors;
        this.alertSystem = alertSystem;
    }

    public void checkHealth() {
        System.out.println("\nChecking health for patient: " + patient.getName());
        for (Sensor s : sensors) {
            System.out.println(s.getStatusMessage());
            if (s.isAbnormal()) {
                alertSystem.sendAlert(patient, s.getSensorType() + " abnormal reading detected: " + s.getReading());
            }
        }
    }
}

// Main class
public class ElderlyCareAlertSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("=== Elderly Care Alert System ===");
        System.out.print("Enter patient name: ");
        String name = sc.nextLine();
        System.out.print("Enter patient age: ");
        int age = sc.nextInt();

        // Create Patient
        Patient patient = new Patient(name, age);

        // Create Sensors
        HeartRateSensor heartRate = new HeartRateSensor();
        TemperatureSensor temperature = new TemperatureSensor();
        BloodPressureSensor bp = new BloodPressureSensor();

        // Take input readings
        System.out.print("Enter Heart Rate (bpm): ");
        heartRate.setReading(sc.nextDouble());
        System.out.print("Enter Body Temperature (°C): ");
        temperature.setReading(sc.nextDouble());
        System.out.print("Enter Blood Pressure (mmHg): ");
        bp.setReading(sc.nextDouble());

        // Create Alert System
        AlertSystem alert = new AlertSystem();

        // Create HealthMonitor and check readings
        Sensor[] sensors = {heartRate, temperature, bp};
        HealthMonitor monitor = new HealthMonitor(patient, sensors, alert);
        monitor.checkHealth();

        sc.close();
    }
}