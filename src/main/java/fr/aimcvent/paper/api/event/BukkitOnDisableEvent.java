package fr.aimcvent.paper.api.event;

import fr.aimcvent.paper.api.PaperService;

public class BukkitOnDisableEvent extends BukkitEvent {
    public BukkitOnDisableEvent(PaperService service) {
        super(service);
    }
}
