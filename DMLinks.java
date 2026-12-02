package designmultiverse1;

import java.util.List;

/**
 *
 * @author leningzi
 */
public class DMLinks {

    public static void main(String[] args) {
        // We suppose that design transitions and evolution linksare created manually

        // Slices
        Slice mm1 = new Slice("mm1", "commit-A");
        Slice mm2 = new Slice("mm2", "commit-B");

        // Evolution Links
        List<EvolutionLink> links = List.of(

            new EvolutionLink(
                new SliceElement("mm1", "Service"),
                new SliceElement("mm2", "Service")
            ),

            new EvolutionLink(
                new SliceElement("mm1", "Port"),
                new SliceElement("mm2", "Port")
            ),

            new EvolutionLink(
                new SliceElement("mm1", "Service.inPort"),
                new SliceElement("mm2", "Service.ports")
            ),

            new EvolutionLink(
                new SliceElement("mm1", "Service.outPort"),
                new SliceElement("mm2", "Service.ports")
            )
        );

        // Design Transition
        DesignTransition mm1_mm2 = new DesignTransition(mm1, mm2, links);

        // Display the design transition
        System.out.println(mm1_mm2);
        
    }
}
