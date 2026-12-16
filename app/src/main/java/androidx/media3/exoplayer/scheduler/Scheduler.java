package androidx.media3.exoplayer.scheduler;

import androidx.media3.common.util.UnstableApi;

/* JADX INFO: loaded from: classes2.dex */
@UnstableApi
public interface Scheduler {
    boolean cancel();

    Requirements getSupportedRequirements(Requirements r3);

    boolean schedule(Requirements r3, String r4, String r5);
}
