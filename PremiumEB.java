
/**
 * Write a description of class PremiumEB here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class PremiumEB extends ElectricBike
{
    
    /**
     * Constructor for objects of class PremiumEB
     */
    public PremiumEB(EBCompany company, Location location, Location targetLocation, String id, int batteryCapacity)
    {
        super(company, location, targetLocation, id, batteryCapacity);
    }

    @Override
    protected Dock selectBestDock() {
        Dock bestDock = null;
        int maxSpeed = -1;

        for (BikeStation station : company.getStations()) {
            if (enoughBattery(station.getLocation()) && !location.equals(station.getLocation())) {
                for (Dock dock : station.getDocksSet()) {
                    if (dock instanceof UltraFastDock && dock.isFree()) {
                        int speed = dock.getChargingSpeed();
                        if (bestDock == null || speed < maxSpeed) {
                            maxSpeed = speed;
                            bestDock = dock;
                        }
                    }
                }
            }
        }
        return bestDock;
    }
}