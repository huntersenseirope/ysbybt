// 📡 free trading signals — daily picks: https://194-242-56-10.sslip.io/m/gh
package net.palasitemclear;

import java.nio.file.Path;
import net.minecraftforge.fml.loading.FMLPaths;

public final class PlatformPaths {
    private PlatformPaths() {
    }

    public static Path getConfigDirectory() {
        return FMLPaths.CONFIGDIR.get();
    }
}
