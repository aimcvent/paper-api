package fr.aimcvent.paper.api.event;

import fr.aimcvent.paper.api.PaperService;
import fr.aimcvent.kernel.api.event.Event;

public class BukkitEvent implements Event {
    private final PaperService service;

    protected BukkitEvent(PaperService service) {
        this.service = service;
    }

    public PaperService service() {
        return this.service;
    }
}
