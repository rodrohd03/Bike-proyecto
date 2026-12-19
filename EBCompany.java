import java.util.*;

/**
 * Models the operation of an Electric Bike (EB) Company. 
 * It manages a fleet of {@link ElectricBike}s and a network of {@link BikeStation}s.
 * * @author David J. Barnes and Michael Kölling
 * @author DP classes
 * @version 2026.10.13
 */
public class EBCompany  
{
    public static final int movingCost = 5;
    private static EBCompany instance = null; // ya que en singleton solo se puede crear una
    
    private String name;
    private List<ElectricBike> subscribedBikes;
    private List<BikeStation> stations;
    private Map<String, Set<ElectricBike>> rechargeNotifications;

    /**
     * Constructor for objects of class EBCompany.
     * @param name The name of the company.
     */
    private EBCompany(String name) // es privado para que no se puedan crear mas
    {
        this.name = name;
        this.subscribedBikes = new ArrayList<>();
        this.stations = new ArrayList<>();
        this.rechargeNotifications = new TreeMap<>();
    }

    
    public static EBCompany getInstance(String name){ //para devolver la instancia si se necesita en otro sitio(se crea con esto no con new)
        if(instance == null){
            instance = new EBCompany(name);
        }
        return instance;
    }
    
    
    /**
     * Adds an {@link ElectricBike} to the company's fleet.
     * @param bike The electric bike to add.
     */
    public void addElectricBike(ElectricBike bike)
    {       
        if(bike != null){
            subscribedBikes.add(bike);
        }
    }

    
    /**
     * Adds a {@link BikeStation} to the company's network.
     * @param station The bike station to add.
     */
    public void addBikeStation(BikeStation station)
    {       
        if(station != null){ 
            stations.add(station);
        }
    }
    
    
    /**
     * Retrieves a {@link BikeStation} by its unique ID.
     * @param id The ID of the station to find.
     * @return The {@link BikeStation} with the matching ID, or {@code null} if not found.
     */
    public BikeStation getBikeStation(String id)
    {
        BikeStation aux = null;
        for(BikeStation station : stations){
            if(station.getId().equals(id)){
                aux = station;
            }
        }
        return aux;
    }

    
    /**
     * Retrieves a {@link BikeStation} by its {@link Location}.
     * @param location The {@link Location} of the station to find.
     * @return The {@link BikeStation} at the matching location, or {@code null} if not found.
     */
    public BikeStation getBikeStation(Location location)
    {
        BikeStation aux = null;
        for(BikeStation station : stations){
            if(station.getLocation().equals(location)){
                aux = station;
            }
        }
        return aux;
    }
    
    
    /**
     * @return the name of the company.
     */
    public String getName()
    {
        return name;
    }
    
    
    /**
     * @return The total number of managed {@link BikeStation}s.
     */
    public int getNumberOfStations(){
        return stations.size();
    }
    
    
    /**
     * @return The total number of managed {@link ElectricBike}s.
     */
    public int getNumberOfBikes(){
        return subscribedBikes.size();
    }
    
    
    /**
     * Clears all managed bikes and stations, resetting the company to an empty state.
     */
    public void reset(){
        subscribedBikes.clear();
        stations.clear();
        rechargeNotifications.clear();
    }
    
    
    /**
     * @return List<BikeStation> stations as an ArrayList
     */
    public List<BikeStation> getStations (){
        return new ArrayList<> (stations);
    }
    
    
    public void notificationRecharge(ElectricBike bike, Dock dock){
        if(bike != null && dock != null){
            String idDock = dock.getIdDock();
            Set<ElectricBike> bikes = rechargeNotifications.get(idDock); //busca ese id, sino esta devuelve null y se puede insertar
            if(bikes == null){
                bikes = new LinkedHashSet<>();
                rechargeNotifications.put(idDock, bikes);
            }
            bikes.add(bike); //se añade la bike en el iddock correspondiente, se ordena solo xq es un LinkedHashSet
        }
    }
}
    
