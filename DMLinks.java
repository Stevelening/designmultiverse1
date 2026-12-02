package design-multiverse1;

/**
 *
 * @author leningzi
 */
public class DMLinks {
    // We suppose that design transitions are created manually
    // Design Transitions
    DesignTransition mm1_mm2 = new DesignTransition("mm1", "mm2");
    
    // Evolution Links
    // todo (manually or automatically?)
    
    // A navigate function to navigate between slices through design transitions
    public void navigate(DesignTransition dt){
        // Forward move (s → t)
        System.out.println("Moved from "+ dt.source + " to " + dt.target);
        
        // Backward move (t → s)
        System.out.println("Moved from "+ dt.target + " to " + dt.source);
    }
}
