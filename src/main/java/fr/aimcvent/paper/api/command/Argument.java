package fr.aimcvent.paper.api.command;

import java.util.List;

public interface Argument {
    String name();

    String converter();

    List<ArgumentConstraint<?>> contraints();

    boolean optional();

    List<Argument> children();
}
