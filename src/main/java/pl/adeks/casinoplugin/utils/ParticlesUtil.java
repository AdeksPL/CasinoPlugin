package pl.adeks.casinoplugin.utils;

import com.comphenix.protocol.PacketType;
import com.comphenix.protocol.ProtocolManager;
import com.comphenix.protocol.events.PacketContainer;
import com.comphenix.protocol.wrappers.EnumWrappers;
import com.comphenix.protocol.wrappers.WrappedParticle;
import java.util.Random;
import org.bukkit.Color;
import org.bukkit.Location;
import org.bukkit.Particle;
import org.bukkit.entity.Player;
import org.bukkit.util.Vector;
import pl.adeks.casinoplugin.basic.CasinoPlugin;

public final class ParticlesUtil {
    public static void sendParticle(final Player player, final Location location, final Location offset, final float maxSpeed, final int count, final WrappedParticle newParticle) {
        final ProtocolManager protocolManager = CasinoPlugin.getPlugin().getProtocolManager();
        final PacketContainer packetContainer = protocolManager.createPacket(PacketType.Play.Server.WORLD_PARTICLES);
        packetContainer.getNewParticles().write(0, newParticle);
        packetContainer.getDoubles().write(0, location.getX());
        packetContainer.getDoubles().write(1, location.getY());
        packetContainer.getDoubles().write(2, location.getZ());
        packetContainer.getFloat().write(0, (float)offset.getX());
        packetContainer.getFloat().write(1, (float)offset.getY());
        packetContainer.getFloat().write(2, (float)offset.getZ());
        packetContainer.getFloat().write(3, maxSpeed);
        packetContainer.getIntegers().write(0, count);
        protocolManager.sendServerPacket(player, packetContainer);
    }
    public static void sendRedStoneParticle(final Player player, final Location location, final Color color, final int size) {
        ParticlesUtil.sendParticle(
                player,
                location,
                new Location(location.getWorld(), 0, 0, 0),
                0,
                1,
                WrappedParticle.create(
                        Particle.REDSTONE,
                        new Particle.DustOptions(color, size)
                )
        );
    }

    public static void generateRoundCircle(final Player player, final Location location, final float roundSize,final Color particleColor, final int particleSize) {
        final int particlesAmount = 100;
        final Random random = new Random();
        for(int i = 0; i < particlesAmount; i++) {
            final double function = i / 100. * 2 * Math.PI;
            final Location particleLocation = location.clone()
                    .add(roundSize * Math.cos(function), Math.abs(random.nextGaussian()) , roundSize * Math.sin(function));
            sendRedStoneParticle(player, particleLocation, particleColor, particleSize);
        }
    }
}
