package agent.forge;

import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.RegisterCommandsEvent;
import net.minecraftforge.event.ServerChatEvent;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.event.entity.player.PlayerEvent;
import net.minecraftforge.event.server.ServerStartedEvent;
import net.minecraftforge.event.server.ServerStoppingEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

/**
 * Forge 1.20.1 入口：只做事件转发，实际逻辑都在 {@link ForgeAdapter}。
 */
@Mod("kajiulibot")
public class KajiuliForge {

    private final ForgeAdapter adapter = new ForgeAdapter();

    public KajiuliForge() {
        MinecraftForge.EVENT_BUS.register(this);
    }

    @SubscribeEvent
    public void onServerStarted(ServerStartedEvent event) {
        adapter.onServerStarted(event.getServer());
    }

    @SubscribeEvent
    public void onServerStopping(ServerStoppingEvent event) {
        adapter.onServerStopping();
    }

    @SubscribeEvent
    public void onServerTick(TickEvent.ServerTickEvent event) {
        if (event.phase == TickEvent.Phase.END) {
            adapter.onTick();
        }
    }

    @SubscribeEvent
    public void onChat(ServerChatEvent event) {
        adapter.onChat(event.getPlayer().getGameProfile().getName(), event.getRawText());
    }

    @SubscribeEvent
    public void onLogin(PlayerEvent.PlayerLoggedInEvent event) {
        adapter.onPlayerJoin(event.getEntity().getGameProfile().getName());
    }

    @SubscribeEvent
    public void onLogout(PlayerEvent.PlayerLoggedOutEvent event) {
        adapter.onPlayerQuit(event.getEntity().getGameProfile().getName());
    }

    @SubscribeEvent
    public void onRegisterCommands(RegisterCommandsEvent event) {
        adapter.registerCommands(event.getDispatcher());
    }
}
