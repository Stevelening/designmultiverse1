package designmultiverse1;

import java.util.List;

/**
 *
 * @author leningzi
 */
public record DesignTransition(Slice source, Slice target, List<EvolutionLink> evolutionLinks) {}