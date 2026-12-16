package ads_mobile_sdk;

import androidx.webkit.OutcomeReceiverCompat;
import androidx.webkit.PrefetchException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class f94 implements OutcomeReceiverCompat {
    public f94() {
    }

    @Override // androidx.webkit.WebViewOutcomeReceiver
    public final void onError(Throwable r3) {
        Intrinsics.h((PrefetchException) r3, "error");
    }

    @Override // androidx.webkit.WebViewOutcomeReceiver
    public final /* bridge */ /* synthetic */ void onResult(Object r3) {
        Void r4 = (Void) r3;
    }
}
