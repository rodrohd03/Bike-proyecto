import java.util.List;
import java.util.ArrayList;
import java.util.Iterator;

/**
 * Model the common elements of an Electric bike (EB) that operates 
 * within the simulation, moving towards a target and potentially recharging.
 * * @author David J. Barnes and Michael Kölling
 * @author DP classes 
 * @version 2026.10.13
 */
public abstract class ElectricBike 
{
    protected String idBike;
    protected EBCompany company;
    protected Location location;
    protected Location rechargingLocation; // Localizacion en la que se recarga la bici
    protected Location targetLocation;
    protected int idleCount;
    protected int batteryCapacity;
    protected int batteryLevel;
    protected int wsCharged;
    protected int chargesCount;
    protected float chargestCost;
    protected boolean arrived;// Si ha llegado a su localizacion destino
    protected boolean canMove;// Si se puede mover
    protected List<Dock> docks;
    protected int arrivingStep; // Cuando llega la bici a su destino
    protected Dock targetDock; // Cada bici recarga en un tipo de dock diferente
    /**
     * Constructor of class ElectricBike.
     * @param company The EB's operating company. Must not be null.
     * @param location The EB's starting {@link Location}. Must not be null.
     * @param targetLocation The EB's final destination {@link Location}. Must not be null.
     * @param id The identificator of the bike.
     * @param batteryCapacity The maximum capacity of the battery.
     * @throws NullPointerException If company, location, or targetLocation is null.
     */
    public ElectricBike(EBCompany company, Location location, Location targetLocation, String id, int batteryCapacity)
        {
            if (location == null||targetLocation == null||company ==null) {
            throw new NullPointerException("Location/targetLocation/EBCompany cannot be null");
        }
            idBike = id;
            this.company = company;
            this.location = location;
            this.targetLocation = targetLocation;
            idleCount= 0;
            this.batteryCapacity = batteryCapacity;
            batteryLevel = this.batteryCapacity;
            wsCharged = 0;
            rechargingLocation = null;
            chargesCount = 0;
            chargestCost = 0;
            docks = new ArrayList<> ();
            arrived = false; 
            canMove = false; 
            arrivingStep = 9999; 
    }
    
    @Override
    public boolean equals(Object obj){
    
    if(this == obj) {
        return true; //Ambos referencian al mismo objeto
    }
    if(!(obj instanceof ElectricBike)) {
        return false; //Tienen diferentes tipos
    }
    ElectricBike other = (ElectricBike) obj;
    return other.getIdBike().equals(getIdBike()) && other.getBatteryCapacity()==getBatteryCapacity(); 
    //Revisa las variables críticas de diferenciación, el ID y su BatteryCapacity
    }
    @Override
    public int hashCode(){
        int result = 7;
        result = 3 * result + getIdBike().hashCode();
        result = getBatteryCapacity() * result + 5;
        return result;
    }
    /**
     * @return The id of the electric bike.
     */
    public String getIdBike()
    {
        return idBike;    
    }
    /**
     * @return If the bike is available to move.
     */
    public boolean getCanMove()
    {
        return canMove;    
    }
    /**
     * @return If the bike has arrived to its target location.
     */
    public boolean getArrived()
    {
        return arrived;    
    }

    /**
     * Set the current location.
     * @param location Where it is. Must not be null.
     * @throws NullPointerException If location is null.
     */
    public void setLocation(Location location)
    {
        if (location == null) {
            throw new NullPointerException("Location cannot be null");
        }
        this.location = location;
    }

    /**
     * Get the final target location.
     * @return Where this bike is ultimately headed.
     */
    public Location getTargetLocation()
    {
        return targetLocation;    
    }
    
    /**
     * Get the batteryCapacity.
     * @return the amount of kwh the bike can hold.
     */
    public int getBatteryCapacity()
    {
        return batteryCapacity;    
    }
    
    /**
     * Get the batteryLevel.
     * @return the battery percentage.
     */
    public int getBatteryLevel()
    {
        return batteryLevel;    
    }

    /**
     * Get the temporary recharging location.
     * @return The {@link Location} of the next {@link BikeStation} to visit, or null if no recharge is planned.
     */
    public Location getRechargingLocation()
    {
        return rechargingLocation;
    }
    
    /**
     * Get the step number the bike arrived to its destiny.
     * @return arrivingStep.
     */
    public int getArrivingStep(){
        return arrivingStep;
    }
    
    /**
     * Get List<Dock> of docks where the bike recharged.
     * @return {@link docks}.
     */
    public List<Dock> getDocks(){
        return new ArrayList<> (docks);
    }
    
    /**
     * Checks if the current battery level is sufficient to cover a given distance.
     * @param location The target location to reach
     * @return true if the bike has enough battery, false otherwise
     */
    public boolean enoughBattery(Location location1)
    {
        if(batteryLevel / EBCompany.movingCost >= location.distance(location1)){
            return true;
        }
        else{
            return false;
        }
    }

    /**
     * Set the required final target location.
     * @param location Where to go. Must not be null.
     * @throws NullPointerException If location is null.
     */
    public void setTargetLocation(Location location)
    {
        if (location == null) {
            throw new NullPointerException("Location cannot be null");
        }
        targetLocation = location;
    }

    /**
     * Gets a string representation of the planned route, including the recharging stop if one exists.
     * @return A string showing the route: {@code currentLocation -> [rechargingLocation ->] targetLocation}.
     */
    public String getStringRoute()
    {
       return "Localizacion actual: " + location + " Localizacion de recarga: " +rechargingLocation + " Localizacion destino: " + targetLocation;
    }

    protected abstract Dock selectBestDock();
    /**
     * **Antiguo Texto de CalculateRechargingPosition()
     * 
     *List<BikeStation> stations = company.getStations();
     *int minD = 999;//tamaño que nunca se accederá
     *canMove=true;
     *
     *  **No permite ir a un station sin docks libres**
     *for(int i = 0; i<stations.size();i++){ 
     *if(enoughBattery(stations.get(i).getLocation())){
     *  if(!location.equals(stations.get(i).getLocation())){  
     *      if(minD > location.distance(stations.get(i).getLocation()) + targetLocation.distance(stations.get(i).getLocation())){
     *         if (stations.get(i).getFreeDock() != null){//esta funcion checkea que tenga docks libres
     *           minD = location.distance(stations.get(i).getLocation()) + targetLocation.distance(stations.get(i).getLocation());
     *           rechargingLocation = stations.get(i).getLocation();
     *          }
     *      }
     *  }
     * }
     *}
     *if (minD == 999){
     *  //System.out.println ("No hay estaciones con docks libres");
     *  rechargingLocation = null;
     *  canMove = false;
     *}
    **/
    
    /**
     * Determines the optimal intermediate {@link BikeStation} to visit for recharging
     * if the bike cannot reach the final target directly.
     * Sets {@code rechargingLocation} to the chosen station's location.
     */
    public void calculateRechargingPosition()
    {
        targetDock = selectBestDock();
        if (targetDock != null) {
        // Buscamos la estacion a la que pertenece ese dock para fijar rechargingLocation
        for (BikeStation station : company.getStations()) {
            if (station.getDocksSet().contains(targetDock)) { 
                rechargingLocation = station.getLocation();
                break;
            }
        }
        canMove = true;
    } else {
        rechargingLocation = null;
        canMove = false;
    }
    }


     /**
     * Calculates the optimal route for the bike. 
     * If there isn't enough battery to reach the target, it attempts to find an intermediate   
     * {@link BikeStation} and sets it as the {@code rechargingLocation}.
     * No permite ir a una station que no tenga docks libres, la complejidad sigue siendo de O(n) porque no recorre la lista 2 veces 
     */
    public void calculateRoute()
    {
        if(enoughBattery(targetLocation)){
            canMove = true;
            rechargingLocation = null;
        }
        else{
            calculateRechargingPosition();
        }
    }
    
    /**
     * Get the Manhattan-like distance to the final target location from the current location.
     * @return The distance to the target location.
     */
    public int distanceToTheTargetLocation()
    {
        return location.distance(targetLocation);
    }
 

    /**
     * Increments the count of recharges performed by this bike.
     */
    public void incrementCharges()
    {
        chargesCount ++;
    }

    /**
     * Adds a cost amount to the total charges cost.
     * @param Dock The dock where the bike is being charged, to obtain the charge fee
     */
    public void incrementChargesCost(Dock dock)
    {
        if(dock != null){
            chargestCost += dock.calculateChargingCost(this); // con llamar al metodo de dock lo hace el
        }
    }
    
    /**
     * Increases the amount of WsCharged by the amount charged.
     */
    public void incrementWsCharged()
    {
        wsCharged = wsCharged + batteryCapacity - batteryLevel;
    }
    
    /**
     * Simulates the recharging process when the bike arrives at a {@code rechargingLocation}.
     * The battery is charged to full capacity, the cost is calculated, and the route is recalculated.
     * @param step The current step in wich the recharge take place
     */
    public void recharge(int step)
    {
        List<BikeStation> stations = company.getStations();
        boolean found = false;
        Dock dockR = null;
        BikeStation aux = null;
        Iterator<BikeStation> it = stations.iterator();
        while(it.hasNext() && found == false){
            aux = it.next();
            if (location.equals(aux.getLocation())){
                found = true;   
                dockR = aux.getFreeDock();
                if(dockR != null && dockR.isCompatible(this) ){ //hay q comprobar q es compatible, sino no se puede
                    dockR.recharge(this);
                }
                else{
                    dockR = null;
                }
            }
        }
        
        if(dockR == null){ //si no encuentra ninguno en lo siguiente trabaja con null y daria fallos
            canMove = false;
            return;
        }
        //Variables necesarias para mostrar el mensaje del paso
        int charged= batteryCapacity-batteryLevel;
        float cost= dockR.calculateChargingCost(this);
        
        incrementWsCharged();
        docks.add(dockR);
        incrementCharges();
        incrementChargesCost(dockR);
        batteryLevel=batteryCapacity;
        //Mensaje del paso
        System.out.println("(step: " + step + " - ElectricBike: " + idBike + 
        " recharges: " + charged + "wh at dock: " + 
        dockR.getIdDock() + " with cost: " + cost + "€ ********)");
        
        notifyRecharge(dockR); //hay que notificar la recarga
        calculateRoute();
        dockR.setFree();
    }   

    /**
     * Reduces the battery level by the cost of one movement step (defined in {@link EBCompany#MOVINGCOST}).
     * Ensures the battery level does not go below zero.
     */
    public void reduceBatteryLevel(){
        batteryLevel = batteryLevel - EBCompany.movingCost;
        if (batteryLevel < 0) {
        batteryLevel = 0;
        }
    }
    
    /**
     * Carries out a single step of the bike's actions.
     * Moves one step towards the target (recharging or final) reducing its battery level or stays idle.
     * @param step The current step of the simulation
     */
    public void act(int step)
    {
        if(!arrived && canMove){
            if(rechargingLocation == null){
                location = location.nextLocation(targetLocation);
                reduceBatteryLevel();
                if(location.equals(targetLocation)){
                    arrived = true;
                    arrivingStep= step;
                    //Mensaje de llegada del paso
                    System.out.println("(step: " + step + " - ElectricBike: " 
                    + idBike + " at target destination ********)");
                }
            }
            else{
                if(!location.equals(rechargingLocation)){
                    location = location.nextLocation(rechargingLocation);
                    reduceBatteryLevel();
                }
                if(location.equals(rechargingLocation)){
                    recharge(step);
                    rechargingLocation = null;
                }
            }
        }
        else{
            idleCount++; 
        }
    }
   
    /**
     * Returns a detailed string representation of the electric bike.
     * @return A string containing the bike's name, plate, battery info, charge counts, costs, idle count, and route.
     */
    @Override
    public String toString(){
        if(rechargingLocation == null){
        return "ElectricBike: " + idBike + ", " + batteryCapacity + "wh, " + batteryLevel + "wh, " + chargesCount + ", " + chargestCost + "€, " + 
        idleCount + ", " + location + ", " + targetLocation;    
        }
        else{
        return "ElectricBike: " + idBike + ", " + batteryCapacity + "wh, " + batteryLevel + "wh, " + chargesCount + ", " + chargestCost + "€, " + 
        idleCount + ", " + location + ", " +rechargingLocation + ", " + targetLocation;
        }
    }
    
    public String toStringFinal(){
        String cad;
        if(rechargingLocation == null){
        cad = "(" + "ElectricBike: " + idBike + ", " + batteryCapacity + "wh, " + batteryLevel + "wh, " + chargesCount + ", " + chargestCost + "€, " + 
        idleCount + ", " + location + ", " + targetLocation + ")";    
        }
        else{
        cad = "(" + "ElectricBike: " + idBike + ", " + batteryCapacity + "wh, " + batteryLevel + "wh, " + chargesCount + ", " + chargestCost + "€, " + 
        idleCount + ", " + location + ", " +rechargingLocation + ", " + targetLocation + "(";
        }
        
        for(Dock dock : docks){
                cad = cad + "\n" + "(Dock: " + dock.getIdDock() + ")";
        }
        return cad;
    }

    
    protected void notifyRecharge(Dock dock){ //en priority no se necesita
        company.notificationRecharge(this,dock);
    }
}
