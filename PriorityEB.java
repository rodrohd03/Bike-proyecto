
/**
 * Write a description of class PriorityEB here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class PriorityEB extends ElectricBike
{
    public PriorityEB(EBCompany company, Location location, Location targetLocation, String id, int batteryCapacity) {
        super(company, location, targetLocation, id, batteryCapacity);
    }

    @Override
    protected Dock selectBestDock() {
        Dock bestDock = null;
        int Dmin= 99999;

        for (BikeStation station : company.getStations()) {
            if (enoughBattery(station.getLocation()) && !location.equals(station.getLocation())) {
                int distToTarget = station.getLocation().distance(targetLocation);
                for (Dock dock : station.getDocksSet()) {
                    if (dock instanceof PriorityDock && !dock.isFree()) {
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

    @Override
    public void act(int step) {
    //Terminar
    }
}
