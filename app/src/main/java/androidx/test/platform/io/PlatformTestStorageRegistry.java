package androidx.test.platform.io;

import androidx.test.internal.platform.ServiceLoaderWrapper;
import androidx.test.internal.util.Checks;

/* JADX INFO: loaded from: classes2.dex */
public final class PlatformTestStorageRegistry {
    private static PlatformTestStorage testStorageInstance;

    static {
        testStorageInstance = (PlatformTestStorage) ServiceLoaderWrapper.loadSingleService(PlatformTestStorage.class, new a());
    }

    private PlatformTestStorageRegistry() {
    }

    public static synchronized PlatformTestStorage getInstance() {
        monitor-enter(PlatformTestStorageRegistry.class);
        PlatformTestStorage r3 = testStorageInstance;     // Catch: Throwable -> L7
        monitor-exit(PlatformTestStorageRegistry.class);
        return r3;
    L7:
        th = move-exception;
        throw th;
    }

    public static synchronized void registerInstance(PlatformTestStorage r3) {
        monitor-enter(PlatformTestStorageRegistry.class);
        testStorageInstance = (PlatformTestStorage) Checks.checkNotNull(r3);     // Catch: Throwable -> L7
        monitor-exit(PlatformTestStorageRegistry.class);
        return;
    L7:
        th = move-exception;
        throw th;
    }
}
