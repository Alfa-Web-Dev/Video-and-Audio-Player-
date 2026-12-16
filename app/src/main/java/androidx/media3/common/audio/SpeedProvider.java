package androidx.media3.common.audio;

import androidx.media3.common.util.UnstableApi;

/* JADX INFO: loaded from: classes2.dex */
@UnstableApi
public interface SpeedProvider {
    public static final SpeedProvider DEFAULT = null;

    static {
        DEFAULT = new AnonymousClass1();
    }

    long getNextSpeedChangeTimeUs(long r3);

    float getSpeed(long r3);
}
