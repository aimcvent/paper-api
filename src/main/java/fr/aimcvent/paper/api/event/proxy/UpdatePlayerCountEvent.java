package fr.aimcvent.paper.api.event.proxy;

import fr.aimcvent.kernel.api.event.Event;

public record UpdatePlayerCountEvent(int playerCount) implements Event {}
