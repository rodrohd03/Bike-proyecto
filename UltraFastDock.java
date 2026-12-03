
/**
 * Write a description of class UltraFastDock here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class UltraFastDock extends Dock
{
    

    /**
     * Constructor for objects of class UltraFastDock
     */
    public UltraFastDock(String id, int speed, float fee)
    {
        super(id, speed, fee, DockType.ULTRAFAST);
    }

    @Override
    public boolean isCompatible(ElectricBike bike) {
        return true; // devolver si es premium, pero antes hay que hacer ese tipo de bici
    }
}