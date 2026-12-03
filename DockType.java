
/**
 * Enumeration class DockType - write a description of the enum class here
 * 
 * @author (your name here)
 * @version (version number or date here)
 */
public enum DockType
{
    STANDARD(1.0f),
    PRIORITY(1.0f),
    SOLAR(0.9f),
    ULTRAFAST(1.1f); 
    
    private final float priceMultiplier;
    
    DockType(float priceMultiplier) {
        this.priceMultiplier = priceMultiplier;
    }
    
    
    public float getPriceMultiplier() {
        return priceMultiplier;
    }
    
    //hay que añadir por lo menos el metodo createDock
}