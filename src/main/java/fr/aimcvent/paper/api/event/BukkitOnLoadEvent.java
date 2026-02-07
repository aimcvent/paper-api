package fr.aimcvent.paper.api.event;

import fr.aimcvent.paper.api.PaperService;

public class BukkitOnLoadEvent extends BukkitEvent {
    public BukkitOnLoadEvent(PaperService service) {
        super(service);
    }
}
