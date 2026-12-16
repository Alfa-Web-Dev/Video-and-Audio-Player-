package androidx.webkit;

import androidx.annotation.RestrictTo;

/* JADX INFO: loaded from: classes2.dex */
public abstract class SafeBrowsingResponseCompat {
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public SafeBrowsingResponseCompat() {
    }

    public abstract void backToSafety(boolean r3);

    public abstract void proceed(boolean r3);

    public abstract void showInterstitial(boolean r3);
}
