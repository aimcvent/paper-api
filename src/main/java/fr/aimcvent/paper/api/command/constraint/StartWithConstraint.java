package fr.aimcvent.paper.api.command.constraint;

import fr.aimcvent.paper.api.command.ArgumentConstraint;
import org.bukkit.command.CommandSender;

public class StartWithConstraint implements ArgumentConstraint<String> {
    private final String startsWith;

    public StartWithConstraint(String startsWith) {
        this.startsWith = startsWith;
    }

    @Override
    public boolean accept(CommandSender sender, String type) {
        return type.startsWith(this.startsWith);
    }
}
