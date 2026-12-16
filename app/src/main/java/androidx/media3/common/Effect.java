package androidx.media3.common;

import androidx.media3.common.util.UnstableApi;

/* JADX INFO: loaded from: classes2.dex */
@UnstableApi
public interface Effect {
    default long getDurationAfterEffectApplied(long r3) {
        return r3;
    }
}
