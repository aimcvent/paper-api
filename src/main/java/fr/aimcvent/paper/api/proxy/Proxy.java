package fr.aimcvent.paper.api.proxy;

import org.bukkit.entity.Player;

import java.util.List;

public interface Proxy {
    boolean isEnable();

    int playerCount();

    MessageBuilder builder();

    List<PluginMessageListener> of(String channel, String type);

    void register(PluginMessageListener pluginMessageListener);

    void send(Message message);

    void forward(String server, Message message);

    void send(Player player, String server);

    void sendToLobby(Player player);

    void sendAllToLobby();
}
