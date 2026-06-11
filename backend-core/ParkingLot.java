
import java.util.HashSet;
import java.util.Set;

public class ParkingLot {
    public static enum PermitTypes { 
        Blue,
        Yellow,
        Green,
        Red
    }
    private final String parkingLotName;
    private final int totalCapacity; 
    private int occupiedCount;
    private final Set<PermitTypes> allowedPermitTypes = new HashSet<>();
    private final int nearFullThreshold = 10 ;
    
    public ParkingLot(String lotName, int cap, PermitTypes permitType) {
        
        parkingLotName = lotName;
        totalCapacity = cap;
        occupiedCount = 0;
        allowedPermitTypes.add(permitType);
    }
    
    
    public String getParkingLotName() {
        return parkingLotName;
    }
    public int getTotalCapacity(){
        return totalCapacity;
    }
    public int getNearFullThreshold() {
        return nearFullThreshold;
    }
    
    public boolean isNearFull() {
    return (totalCapacity - occupiedCount) <= nearFullThreshold;
}
     
    public int getOccupiedCount() {
        return occupiedCount;
    }
    
    
    public Set<PermitTypes> getAllowedPermitTypes() {
        
        return allowedPermitTypes;
    }

    
    public boolean parkCar() {
    return parkCar(this.allowedPermitTypes.iterator().next());
}

public boolean parkCar(PermitTypes carPermit) {
    if (!allowedPermitTypes.contains(carPermit)) {
        System.out.println(parkingLotName + ": Parking denied. Permit type " + carPermit + " is not allowed.");
        return false;
    }

    if (occupiedCount < totalCapacity) {
        occupiedCount++;
        System.out.println(parkingLotName + ": Car parked. Remaining space: " +(totalCapacity - occupiedCount));
        return true;
    } else {
        System.out.println(parkingLotName + " Is FULL.cannot park.");
        return false;
    }
}
    
    public boolean leaveLot() {
        if (occupiedCount > 0 ) {
            occupiedCount --;
            System.out.println(parkingLotName + ": Car left. Remaining spaces: " + (totalCapacity - occupiedCount));
            return true;
            
        }
        return false;
    }
}
