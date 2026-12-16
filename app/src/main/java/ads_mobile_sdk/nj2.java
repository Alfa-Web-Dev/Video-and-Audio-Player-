package ads_mobile_sdk;

import com.google.android.libraries.ads.mobile.sdk.internal.signals.Signals;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class nj2 implements um3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f10951a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f10952b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f10953c;

    public nj2(String r3, String r4, String r5) {
        this.f10951a = r3;
        this.f10952b = r4;
        this.f10953c = r5;
    }

    @Override // ads_mobile_sdk.um3
    public final void a(Signals r3) {
        Intrinsics.h(r3, "signals");
        r3.omidVersion = this.f10951a;
        r3.clientOmidVersion = this.f10952b;
        r3.omidPartnerName = this.f10953c;
    }

    public final boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof nj2) == true) goto L8;
        return false;
    L8:
        nj2 r6 = (nj2) r5;
        if (Intrinsics.c(this.f10951a, r6.f10951a) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.f10952b, r6.f10952b) == true) goto L15;
        return false;
    L15:
        if (Intrinsics.c(this.f10953c, r6.f10953c) == true) goto L17;
        return false;
    L17:
        return true;
    }

    public final int hashCode() {
        String r3 = this.f10951a;
        int r4 = 0;
        if (r3 != null) goto L5;
        int r5 = 0;
    L6:
        int r6 = r5 * 31;
        String r7 = this.f10952b;
        if (r7 != null) goto L9;
        int r8 = 0;
    L10:
        int r9 = (r6 + r8) * 31;
        String r10 = this.f10953c;
        if (r10 == null) goto L15;
        r4 = r10.hashCode();
    L15:
        return r9 + r4;
    L9:
        r8 = r7.hashCode();
        goto L10
    L5:
        r5 = r3.hashCode();
        goto L6
    }

    public final String toString() {
        return "OmidSignal(omidVersion=" + this.f10951a + ", clientOmidVersion=" + this.f10952b + ", omidPartnerName=" + this.f10953c + ")";
    }
}
