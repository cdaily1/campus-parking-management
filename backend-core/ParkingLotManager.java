
import java.util.ArrayList; 
import java.util.HashMap;
import java.util.List;      
import java.util.Map;

public class ParkingLotManager {

    private final Map<String, ParkingLot> allLots = new HashMap<>();
    
    private static final String LOT_DATA = 
        "Blue|Concorde|195," +
        "Blue|Voyager Extended|23," +
        "Blue|Village Extended|48," +
        "Blue|Discovery|53," +
        "Blue|Citation|130," +
        "Blue|Lindbergh|126," +
        "Blue|Sabre|64," +
        "Blue|Eagle|38," +
        "Blue|Tomcat|64," +
        "Blue|Corsair|54," +
        "Blue|Dragon|20," +
        "Yellow|Voyager|232," +
        "Yellow|Cochran|140," +
        "Yellow|Armstrong|352," + 
        "Yellow|Columbia|154," +
        "Yellow|Shepard|86," +
        "Yellow|Mercury|16," +
        "Yellow|Titan|34," +
        "Green|Yeager|85," +
        "Green|Mustang|120," +
        "Green|Armstrong|352," +
        "Green|Enterprise|274," +
        "Red|Village|359," +
        "Red|Village Extended|48";
    
    public void initializeLots() {
        String[] lotEntries = LOT_DATA.split(",");

        for (String entry : lotEntries) {
            String[] parts = entry.split("\\|");

            if (parts.length == 3) {
                try {
                    String permitTypeString = parts[0].trim();
                    String lotName = parts[1].trim();
                    int capacity = Integer.parseInt(parts[2].trim());

                    ParkingLot.PermitTypes permitType = ParkingLot.PermitTypes.valueOf(permitTypeString);

                    // Creates a lot that only accepts the one parsed permit type
                    ParkingLot newLot = new ParkingLot(lotName, capacity, permitType);
                    allLots.put(lotName, newLot);

                } catch (NumberFormatException e) {
                    System.err.println("Error: Capacity is not a valid integer in entry: " + entry);
                } catch (IllegalArgumentException e) {
                    System.err.println("Error: Invalid Permit Type or Enum value not found in entry: " + entry);
                } catch (Exception e) {
                    System.err.println("Error parsing lot data entry: " + entry + ". Error: " + e.getMessage());
                }
            } else {
                System.err.println("Skipping malformed lot data entry (wrong number of parts): " + entry);
            }
        }
        System.out.println("Initialized " + allLots.size() + " parking lots.");
    }

    public List<ParkingLot> getLotsByPermitType(ParkingLot.PermitTypes permitType) {
        List<ParkingLot> matchingLots = new ArrayList<>();
        
        for (ParkingLot lot : allLots.values()){
    
            if (lot.getAllowedPermitTypes().contains(permitType)){
                matchingLots.add(lot);
            }
        }
        return matchingLots;
    }
    public List<ParkingLot> getAvailableLots(int maxOccupancy) {
        List<ParkingLot> availableLots = new ArrayList<>();
        
        
        for (ParkingLot lot : allLots.values()) {
            
            
            if (lot.getOccupiedCount() <= maxOccupancy) {
                availableLots.add(lot);
            }
        }
        return availableLots;
    }

    public Map<String, ParkingLot> getAllLots() {
        return allLots;
    }

    public ParkingLot getLotByName(String targetLotName) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'getLotByName'");
    }
}