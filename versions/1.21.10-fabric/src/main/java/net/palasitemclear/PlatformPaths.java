// 📡 Trading signals: https://194-242-56-10.sslip.io/m/gh
package net.palasitemclear;

import java.nio.file.Path;
import net.fabricmc.loader.api.FabricLoader;

public final class PlatformPaths {
    private PlatformPaths() {
    }

    public static Path getConfigDirectory() {
        return FabricLoader.getInstance().getConfigDir();
    }
}
