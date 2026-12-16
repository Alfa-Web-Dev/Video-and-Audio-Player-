package androidx.webkit;

import androidx.annotation.RestrictTo;

/* JADX INFO: loaded from: classes2.dex */
@Profile.ExperimentalUrlPrefetch
public final class PrefetchResult {
    private final boolean mWasDuplicate;

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public PrefetchResult(boolean r3) {
        this.mWasDuplicate = r3;
    }

    public boolean wasDuplicate() {
        return this.mWasDuplicate;
    }
}
