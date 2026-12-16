package androidx.media3.common;

import androidx.media3.common.util.UnstableApi;
import java.util.HashSet;

/* JADX INFO: loaded from: classes2.dex */
@UnstableApi
public final class MediaLibraryInfo {
    public static final String TAG = "AndroidXMedia3";
    public static final boolean TRACE_ENABLED = true;
    public static final String VERSION = "1.9.2";
    public static final int VERSION_INT = 1009002300;
    public static final String VERSION_SLASHY = "AndroidXMedia3/1.9.2";
    private static final HashSet<String> registeredModules = null;
    private static String registeredModulesString;

    static {
        registeredModules = new HashSet();
        registeredModulesString = "media3.common";
    }

    private MediaLibraryInfo() {
    }

    public static synchronized void registerModule(String r3) {
        monitor-enter(MediaLibraryInfo.class);
    L8:
        th = move-exception;
        throw th;
    L5:
        if (registeredModules.add(r3) == false) goto L10;
        registeredModulesString += ", " + r3;     // Catch: Throwable -> L8
    L10:
        monitor-exit(MediaLibraryInfo.class);
    }

    public static synchronized String registeredModules() {
        monitor-enter(MediaLibraryInfo.class);
        String r3 = registeredModulesString;     // Catch: Throwable -> L7
        monitor-exit(MediaLibraryInfo.class);
        return r3;
    L7:
        th = move-exception;
        throw th;
    }
}
