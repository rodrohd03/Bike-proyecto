
/**
 * Write a description of class UrbanEB here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class UrbanEB extends ElectricBike
{
    

    /**
     * Constructor for objects of class UrbanEB
     */
    public UrbanEB(EBCompany company, Location location, Location targetLocation, String id, int batteryCapacity)
    {
        super(company, location, targetLocation, id, batteryCapacity);
    }

    @Override
    protected Dock selectBestDock() {
        Dock bestDock = null;
        float Dmin= Float.MAX_VALUE;

        for (BikeStation station : company.getStations()) {
            if (enoughBattery(station.getLocation()) && !location.equals(station.getLocation())) {
                for (Dock dock : station.getDocksSet()) {
                    if ((dock instanceof StandardDock || dock instanceof SolarDock) && dock.isFree()) {
                        float dockCost = dock.calculateChargingCost(this);//para quedarnos con el de menor coste
                        if (bestDock == null || dockCost < Dmin) {
                            Dmin = dockCost;
                            bestDock = dock;
                        }
                    }
                }
            }
        }
        return bestDock;
    }
}