import java.util.*;

class Vehicle implements Comparable<Vehicle> {
    String type;        // "Car", "Bus", "Ambulance", etc.
    String direction;   // "North", "South", "East", "West"
    int arrivalTime;
    boolean isEmergency;

    // Emergency vehicles: Ambulance, FireTruck, Police
    public Vehicle(String type, String direction, int arrivalTime) {
        this.type = type;
        this.direction = direction;
        this.arrivalTime = arrivalTime;
        this.isEmergency = type.equalsIgnoreCase("Ambulance") ||
                           type.equalsIgnoreCase("FireTruck") ||
                           type.equalsIgnoreCase("Police");
    }

    // Emergency vehicles first, then FIFO
    @Override
    public int compareTo(Vehicle v) {
        if (this.isEmergency && !v.isEmergency) return -1;
        if (!this.isEmergency && v.isEmergency) return 1;
        return this.arrivalTime - v.arrivalTime;
    }
}

public class SmartTrafficSignal {
    PriorityQueue<Vehicle> trafficQueue;
    int arrivalCounter = 0;

    public SmartTrafficSignal() {
        trafficQueue = new PriorityQueue<>();
    }

    // Add vehicle dynamically
    public void addVehicle(String type, String direction) {
        arrivalCounter++;
        Vehicle v = new Vehicle(type, direction, arrivalCounter);
        trafficQueue.add(v);
        System.out.println("Added " + type + " from " + direction + (v.isEmergency ? " [Emergency]" : ""));
    }

    // Process traffic
    public void processTraffic() {
        System.out.println("\nProcessing Traffic:");
        Map<String, Integer> countMap = new HashMap<>();
        countMap.put("North", 0);
        countMap.put("South", 0);
        countMap.put("East", 0);
        countMap.put("West", 0);

        while (!trafficQueue.isEmpty()) {
            Vehicle v = trafficQueue.poll();
            countMap.put(v.direction, countMap.get(v.direction) + 1);

            int greenTime = countMap.get(v.direction) * 2; // 2 sec per vehicle
            System.out.println("Green Light for " + v.direction + " | Vehicle: " + v.type +
                               (v.isEmergency ? " [Emergency]" : "") +
                               " | Time: " + greenTime + " sec");
        }
        System.out.println("All traffic processed.\n");
    }

    public static void main(String[] args) {
        SmartTrafficSignal signal = new SmartTrafficSignal();
        Scanner sc = new Scanner(System.in);

        System.out.println("Welcome to Smart Traffic Signal Simulator!");
        System.out.println("Directions: North, South, East, West");
        System.out.println("Vehicles: Car, Bus, Bike, Ambulance, FireTruck, Police");
        System.out.println("Emergency vehicles (Ambulance, FireTruck, Police) get priority!");

        while (true) {
            System.out.print("\nEnter vehicle type (or 'stop' to finish): ");
            String type = sc.nextLine().trim();
            if (type.equalsIgnoreCase("stop")) break;

            System.out.print("Enter vehicle direction: ");
            String direction = sc.nextLine().trim();

            if (!Arrays.asList("North", "South", "East", "West").contains(direction)) {
                System.out.println("Invalid direction! Try again.");
                continue;
            }
            if (!Arrays.asList("Car", "Bus", "Bike", "Ambulance", "FireTruck", "Police").contains(type)) {
                System.out.println("Invalid vehicle type! Try again.");
                continue;
            }

            signal.addVehicle(type, direction);
        }

        signal.processTraffic();
        sc.close();
    }
}
