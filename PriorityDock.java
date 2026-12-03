
/**
 * Write a description of class PriorityDock here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class PriorityDock extends Dock
{
   
    /**
     * Constructor for objects of class PriorityDock
     */
    public PriorityDock(String id, int speed, float fee)
    {
        super(id, speed, fee, DockType.PRIORITY);
    }

    @Override
    public boolean isCompatible(ElectricBike bike)
    {
        return true; //devolver si es priority, pero antes hay que hacer ese tipo de bici
    }
}