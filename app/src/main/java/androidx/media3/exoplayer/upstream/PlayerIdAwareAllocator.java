package androidx.media3.exoplayer.upstream;

import androidx.annotation.RestrictTo;
import androidx.media3.exoplayer.analytics.PlayerId;

/* JADX INFO: loaded from: classes2.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public interface PlayerIdAwareAllocator extends Allocator {
    @Override // androidx.media3.exoplayer.upstream.Allocator
    int getTotalBytesAllocated();

    void setPlayerId(PlayerId r3);
}
