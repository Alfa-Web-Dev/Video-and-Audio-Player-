package com.mbridge.msdk.playercommon.exoplayer2;

import java.util.HashSet;

/* JADX INFO: loaded from: classes5.dex */
public final class ExoPlayerLibraryInfo {
    public static final boolean ASSERTIONS_ENABLED = true;
    public static final String TAG = "ExoPlayer";
    public static final boolean TRACE_ENABLED = true;
    public static final String VERSION = "2.8.4";
    public static final int VERSION_INT = 2008004;
    public static final String VERSION_SLASHY = "ExoPlayerLib/2.8.4";
    private static final HashSet<String> registeredModules = null;
    private static String registeredModulesString;

    static {
        registeredModules = new HashSet();
        registeredModulesString = "goog.exo.core";
    }

    private ExoPlayerLibraryInfo() {
    }

    public static synchronized void registerModule(String r3) {
        monitor-enter(ExoPlayerLibraryInfo.class);
    L8:
        th = move-exception;
        throw th;
    L5:
        if (registeredModules.add(r3) == false) goto L10;
        registeredModulesString += ", " + r3;     // Catch: Throwable -> L8
    L10:
        monitor-exit(ExoPlayerLibraryInfo.class);
    }

    public static synchronized String registeredModules() {
        monitor-enter(ExoPlayerLibraryInfo.class);
        String r3 = registeredModulesString;     // Catch: Throwable -> L7
        monitor-exit(ExoPlayerLibraryInfo.class);
        return r3;
    L7:
        th = move-exception;
        throw th;
    }
}
