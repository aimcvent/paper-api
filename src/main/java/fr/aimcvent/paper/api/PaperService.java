package fr.aimcvent.paper.api;

import fr.aimcvent.paper.api.command.Commands;
import fr.aimcvent.paper.api.entity.Entities;
import fr.aimcvent.paper.api.hotbar.Hotbars;
import fr.aimcvent.paper.api.inventory.Inventories;
import fr.aimcvent.paper.api.inventory.item.Items;
import fr.aimcvent.paper.api.message.Messages;
import fr.aimcvent.paper.api.player.Players;
import fr.aimcvent.paper.api.proxy.Proxy;
import fr.aimcvent.paper.api.sidebar.Sidebars;
import fr.aimcvent.paper.api.tab.TabListSender;
import fr.aimcvent.paper.api.title.Titles;
import fr.aimcvent.paper.api.translation.Translations;
import fr.aimcvent.kernel.api.configuration.WithConfiguration;
import fr.aimcvent.kernel.api.service.Service;
import org.bukkit.plugin.Plugin;

public interface PaperService extends Service, WithConfiguration {
    Plugin plugin();

    Translations translations();

    Messages messages();

    Inventories inventories();

    Items items();

    Commands commands();

    Proxy proxy();

    Sidebars sidebars();

    Titles titles();

    Hotbars hotbars();

    Entities entities();

    Players players();

    TabListSender tabListOf(Service service);
}
