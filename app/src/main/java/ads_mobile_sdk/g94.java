package ads_mobile_sdk;

import androidx.webkit.PrerenderException;
import androidx.webkit.PrerenderOperationCallback;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class g94 implements PrerenderOperationCallback {
    public g94() {
    }

    @Override // androidx.webkit.PrerenderOperationCallback
    public final void onError(PrerenderException r3) {
        Intrinsics.h(r3, "error");
    }

    @Override // androidx.webkit.PrerenderOperationCallback
    public final void onPrerenderActivated() {
    }
}
