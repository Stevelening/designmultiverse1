package design-multiverse1;

/**
 *
 * @author leningzi
 */
public class EvolutionLink {
    String source, target;
    DesignTransition dt;
    
    public EvolutionLink(String source, String target, DesignTransition dt){
        this.source = source;
        this.target = target;
        this.dt = dt;
    }
}
