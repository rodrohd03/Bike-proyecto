
/**
 * Write a description of class CommonEB here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class CommonEB extends ElectricBike
{
    

    /**
     * Constructor for objects of class CommonEB
     */
    public CommonEB(EBCompany company, Location location, Location targetLocation, String id, int batteryCapacity)
    {
        super(company, location, targetLocation, id, batteryCapacity);
    }

    @Override
    protected Dock selectBestDock() {
        Dock bestDock = null;
        int Dmin= 99999;

        for (BikeStation station : company.getStations()) {
            if (enoughBattery(station.getLocation()) && !location.equals(station.getLocation())) {
                int distToTarget = location.distance(station.getLocation()) + targetLocation.distance(station.getLocation());//usa el criterio de electricBike
                for (Dock dock : station.getDocksSet()) {
                    if (dock instanceof StandardDock && dock.isFree()) {
                        if (bestDock == null || distToTarget < Dmin) {
                            Dmin = distToTarget;
                            bestDock = dock;
                        }
                    }
                }
            }
        }
        return bestDock;
    }
}