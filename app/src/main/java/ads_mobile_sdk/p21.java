package ads_mobile_sdk;

import com.google.android.libraries.ads.mobile.sdk.common.MediationAdError;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class p21 extends m21 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final MediationAdError f12026c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final jn1 f12027d;

    public /* synthetic */ p21(MediationAdError r3) {
        this(r3, jn1.f7983h);
    }

    @Override // ads_mobile_sdk.m21
    public final jn1 a() {
        return this.f12027d;
    }

    @Override // ads_mobile_sdk.m21
    public final MediationAdError c() {
        return this.f12026c;
    }

    public final MediationAdError d() {
        return this.f12026c;
    }

    public final boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof p21) == true) goto L8;
        return false;
    L8:
        p21 r6 = (p21) r5;
        if (Intrinsics.c(this.f12026c, r6.f12026c) == true) goto L12;
        return false;
    L12:
        if (this.f12027d == r6.f12027d) goto L14;
        return false;
    L14:
        return true;
    }

    public final int hashCode() {
        int r3 = this.f12026c.hashCode() * 31;
        return this.f12027d.hashCode() + r3;
    }

    public final String toString() {
        return "InternalMediationAdError(mediationAdError=" + this.f12026c + ", internalErrorCode=" + this.f12027d + ")";
    }

    public p21(MediationAdError r3, jn1 r4) {
        Intrinsics.h(r3, "mediationAdError");
        Intrinsics.h(r4, "internalErrorCode");
        super(r4, 0);
        this.f12026c = r3;
        this.f12027d = r4;
    }
}
