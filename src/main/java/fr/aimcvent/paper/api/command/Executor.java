package fr.aimcvent.paper.api.command;

import org.bukkit.command.CommandSender;

public interface Executor {
    void configuration(ConfigurationBuilder configuration);

    boolean execute(CommandSender sender, Input input);
}
