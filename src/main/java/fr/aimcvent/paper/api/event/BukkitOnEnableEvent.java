package fr.aimcvent.paper.api.event;

import fr.aimcvent.paper.api.PaperService;

public class BukkitOnEnableEvent extends BukkitEvent {
    public BukkitOnEnableEvent(PaperService service) {
        super(service);
    }
}
