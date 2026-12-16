package ads_mobile_sdk;

import com.google.android.libraries.ads.mobile.sdk.internal.signals.Signals;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class ym0 implements um3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f19187a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f19188b;

    public ym0(String r3, boolean r4) {
        Intrinsics.h(r3, "creativePreviewToken");
        this.f19187a = r3;
        this.f19188b = r4;
    }

    @Override // ads_mobile_sdk.um3
    public final void a(Signals r3) {
        Intrinsics.h(r3, "signals");
        if (this.f19187a.length() <= 0) goto L6;
        r3.creativeToken = this.f19187a;
    L6:
        if (this.f19188b == false) goto L9;
        r3.debugSignalsEnabled = "1";
        return;
    }

    public final boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof ym0) == true) goto L8;
        return false;
    L8:
        ym0 r6 = (ym0) r5;
        if (Intrinsics.c(this.f19187a, r6.f19187a) == true) goto L12;
        return false;
    L12:
        if (this.f19188b == r6.f19188b) goto L14;
        return false;
    L14:
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [int] */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3 */
    public final int hashCode() {
        int r3 = this.f19187a.hashCode() * 31;
        boolean r4 = this.f19188b;
        ?? r5 = r4;
        if (r4 == false) goto L6;
        r5 = 1;
    L6:
        return r3 + r5;
    }

    public final String toString() {
        return "DebugSignal(creativePreviewToken=" + this.f19187a + ", isTroubleshooting=" + this.f19188b + ")";
    }
}
