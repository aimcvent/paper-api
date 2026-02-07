package fr.aimcvent.paper.api.command;

public interface ArgumentBuilder {
    ArgumentBuilder name(String name);

    ArgumentBuilder converter(String converter);

    <T> ArgumentBuilder constraints(ArgumentConstraint<T>... constraints);

    ArgumentBuilder append(ArgumentBuilder... arguments);

    ArgumentBuilder optional();

    Argument build();
}
