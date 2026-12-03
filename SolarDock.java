
/**
 * Write a description of class SolarDock here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class SolarDock extends Dock
{


    /**
     * Constructor for objects of class SolarDock
     */
    public SolarDock(String id, int speed, float fee)
    {
        super(id, speed, fee, DockType.SOLAR);
    }

    @Override
    public boolean isCompatible(ElectricBike bike)
    {
        return true; //devolver si es urban, pero antes hay que hacer ese tipo de bici
    }
}