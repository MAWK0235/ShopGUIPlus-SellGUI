package net.mackenziemolloy.shopguiplus.sellgui.utility.sirblobman;

import java.util.logging.Logger;
import org.jetbrains.annotations.NotNull;
import org.bukkit.Bukkit;
import org.bukkit.Server;

public final class VersionUtility {

    static {
        String bukkitVersion = Bukkit.getBukkitVersion();
        if (bukkitVersion.contains("-pre") || bukkitVersion.contains("-rc")) {
            Logger logger = Bukkit.getLogger();
            logger.warning("[ShopGUIPlus-SellGUI] You are using a '-pre' or '-rc' version of spigot.");
            logger.warning("[ShopGUIPlus-SellGUI] Bugs may occur when using a preview version.");
        }
    }

    /**
     * @return The current Minecraft version of the server (Example: 1.16.5)
     */
    public static @NotNull String getMinecraftVersion() {
        String bukkitVersion = Bukkit.getBukkitVersion();
        int firstDash = bukkitVersion.indexOf('-');
        if (firstDash < 0) {
            return bukkitVersion;
        }

        return bukkitVersion.substring(0, firstDash);
    }

    /**
     * @return The current NMS version of the server (Example: 1_16_R3)
     */
    public static @NotNull String getNetMinecraftServerVersion() {
        Server server = Bukkit.getServer();
        Class<? extends Server> serverClass = server.getClass();
        Package serverPackage = serverClass.getPackage();
        String serverPackageName = serverPackage.getName();

        int lastPeriodIndex = serverPackageName.lastIndexOf('.');
        int nextIndex = (lastPeriodIndex + 2);
        return serverPackageName.substring(nextIndex);
    }

    /**
     * @return The current major. Minor version of the server (Example: 1.16)
     */
    public static @NotNull String getMajorMinorVersion() {
        String minecraftVersion = getMinecraftVersion();
        int lastPeriodIndex = minecraftVersion.lastIndexOf('.');
        return (lastPeriodIndex < 2 ? minecraftVersion : minecraftVersion.substring(0, lastPeriodIndex));
    }

    /**
     * @return The current major version of the server as an integer (Example: {@code 1})
     */
    public static int getMajorVersion() {
        try {
            String minecraftVersion = getMinecraftVersion();
            String[] parts = minecraftVersion.split("\\.");
            if (parts.length >= 1) {
                String majorCleaned = parts[0].replaceAll("\\D+", "");
                if (!majorCleaned.isEmpty()) {
                    return Integer.parseInt(majorCleaned);
                }
            }
        } catch (Exception e) {
            // Fallback safety
        }
        return 1;
    }

    /**
     * @return The current minor version of the server as an integer (Example: {@code 16})
     */
    public static int getMinorVersion() {
        try {
            String minecraftVersion = getMinecraftVersion(); // e.g., "1.2.build" or "1.20.4"
            String[] parts = minecraftVersion.split("\\.");
            if (parts.length >= 2) {
                // Strip out any non-digits from the minor version chunk (e.g., "2build" -> "2")
                String minorCleaned = parts[1].replaceAll("\\D+", "");
                if (!minorCleaned.isEmpty()) {
                    return Integer.parseInt(minorCleaned);
                }
            }
        } catch (Exception e) {
            Bukkit.getLogger().warning("[ShopGUIPlus-SellGUI] Failed to safely parse minor version. Defaulting to 20.");
        }
        return 20; // Default fallback to a modern safe version (e.g., 1.20)
    }

    private static int parseLeadingInt(@NotNull String input) {
        int index = 0;
        int length = input.length();
        while (index < length && Character.isDigit(input.charAt(index))) {
            index++;
        }

        if (index <= 0) {
            return 0;
        }

        return Integer.parseInt(input.substring(0, index));
    }
}