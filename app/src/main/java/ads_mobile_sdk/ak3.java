package ads_mobile_sdk;

import com.google.android.libraries.ads.mobile.sdk.common.BaseRequest;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class ak3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final BaseRequest f573a;

    public ak3(BaseRequest r3) {
        Intrinsics.h(r3, "baseRequest");
        this.f573a = r3;
    }

    public final boolean equals(Object r4) {
        if (this != r4) goto L6;
        return true;
    L6:
        if ((r4 instanceof ak3) == true) goto L9;
        return false;
    L9:
        if (Intrinsics.c(this.f573a, ((ak3) r4).f573a) == true) goto L11;
        return false;
    L11:
        return true;
    }

    public final int hashCode() {
        return this.f573a.hashCode();
    }

    public final String toString() {
        return "ServerRequest(baseRequest=" + this.f573a + ")";
    }
}
