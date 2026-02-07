package fr.aimcvent.paper.api.command;

public interface Option {
    String name();

    boolean match(String name);
}
