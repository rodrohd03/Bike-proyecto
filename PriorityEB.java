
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
        if(arrived || !canMove){ // si ya esta en el destino o no se puede mover para
            idleCount++;
            return;
        }
        int pasosDados = 0; //para saber los que lleva
        
        while(pasosDados<2 && !arrived && canMove){
            if(rechargingLocation == null){
                location = location.nextLocation(targetLocation);
                reduceBatteryLevel();
                pasosDados++;
                if(location.equals(targetLocation)){
                    arrived = true;
                    arrivingStep= step;
                    //Mensaje de llegada del paso
                    System.out.println("(step: " + step + " - ElectricBike: " 
                    + idBike + " at target destination ********)");
                    break; //no intenta dar el 2 paso 
                }
            }
            else{
                if(!location.equals(rechargingLocation)){
                    location = location.nextLocation(rechargingLocation);
                    reduceBatteryLevel();
                    pasosDados++;
                }
               if (location.equals(rechargingLocation)) {
                int cargasAntes = chargesCount;
                recharge(step);
                    if (chargesCount > cargasAntes || !canMove) {
                        break; // corta si recargó o si no había dock y quedó parada
                    }
                }
            }
        }
    }
    
    @Override
    protected void notifyRecharge(Dock dock){ 
        // PriorityEB no notifica a la empresa tras recargar
    }
}
