import java.util.List;
import java.util.Scanner;

// Test main
public class Main {
    
    public static void main(String[] args) {
        
        System.out.println("Parking Lot System Test with User Input");
        
        ParkingLotManager manager = new ParkingLotManager();
        manager.initializeLots();

        Scanner scanner = new Scanner(System.in);
        String colorInput = "";
        ParkingLot.PermitTypes userPermit = null;
        boolean isValidColor = false;

        while (!isValidColor) {
            System.out.print("Enter your pass color (Blue, Yellow, Green, or Red): ");
            colorInput = scanner.nextLine().trim();

            try {
                userPermit = ParkingLot.PermitTypes.valueOf(colorInput);
                isValidColor = true;
            } catch (IllegalArgumentException e) {
                System.out.println("Invalid color. Please try again.");
            }
        }
        
        scanner.close();

        List<ParkingLot> matchingLots = manager.getLotsByPermitType(userPermit);

        if (matchingLots.isEmpty()) {
            System.out.println("No parking lots accept the " + userPermit + " pass.");
            return;
        }

        ParkingLot firstLot = matchingLots.get(0);
        
        System.out.println("Lot Found: " + firstLot.getParkingLotName());
        System.out.println("Capacity: " + firstLot.getTotalCapacity());
        System.out.println("Initial Occupancy: " + firstLot.getOccupiedCount());

        int targetOccupancy = firstLot.getTotalCapacity() - firstLot.getNearFullThreshold();
        int carsToPark = targetOccupancy + 1;

        for (int i = 0; i < carsToPark; i++) {
            firstLot.parkCar(); 
        }

        System.out.println("Current Occupancy: " + firstLot.getOccupiedCount());
        
        if (firstLot.isNearFull()) {
            System.out.println("Status: NEAR FULL");
        } else {
            System.out.println("Status: PLENTY OF SPACE");
        }
    }
}