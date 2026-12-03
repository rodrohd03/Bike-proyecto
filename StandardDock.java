
/**
 * Write a description of class StandardDock here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class StandardDock extends Dock
{

    /**
     * Constructor for objects of class StandardDock
     */
    public StandardDock(String id, int speed, float fee)
    {
        super(id, speed, fee, DockType.STANDARD);
    }

    @Override
    public boolean isCompatible(ElectricBike bike)
    {
        return true; // devolver si es common o urban, pero antes hay que hacer esos tipos en bike
    }
}