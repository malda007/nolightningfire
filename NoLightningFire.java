package com.example.nolightningfire;

import net.minecraftforge.fml.IExtensionPoint;
import net.minecraftforge.fml.ModLoadingContext;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.network.NetworkConstants;

@Mod(NoLightningFire.MOD_ID)
public class NoLightningFire {
    public static final String MOD_ID = "nolightningfire";

    public NoLightningFire() {
        // Clients without this mod can still join, and the server list shows no mismatch.
        ModLoadingContext.get().registerExtensionPoint(
                IExtensionPoint.DisplayTest.class,
                () -> new IExtensionPoint.DisplayTest(
                        () -> NetworkConstants.IGNORESERVERONLY,
                        (remoteVersion, isFromServer) -> true));
    }
}
