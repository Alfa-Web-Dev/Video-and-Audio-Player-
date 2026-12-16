package com.unity3d.coherence;

import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes6.dex */
final class CoherenceBridge {
    static {
        System.loadLibrary("unitycoherencenative");
    }

    private CoherenceBridge() {
    }

    @Nullable
    static native byte[] getCommonAttributes(long r3, int r4, int r5);

    @Nullable
    static native byte[] getVersions(long r3);

    static native long init(Coherence r3, String r4, int r5);

    static native boolean isInitialized(long r3);

    static native void setExternalUserId(long r3, String r4);

    static native void setLogHandler(LogHandler r3);

    static native long vmCreate(long r3, byte[] r4);

    static native void vmDrop(long r3, long r4);

    static native VmInvokeResult vmInvokeMain(long r3, long r4, byte[] r5);

    @Nullable
    static native String vmLastError(long r3);
}
