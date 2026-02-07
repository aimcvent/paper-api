package fr.aimcvent.paper.api.command.constraint;

import fr.aimcvent.paper.api.command.ArgumentConstraint;
import org.bukkit.command.CommandSender;

public class EndWithConstraint implements ArgumentConstraint<String> {
    private final String endsWith;

    public EndWithConstraint(String endsWith) {
        this.endsWith = endsWith;
    }

    @Override
    public boolean accept(CommandSender sender, String type) {
        return type.endsWith(this.endsWith);
    }
}
