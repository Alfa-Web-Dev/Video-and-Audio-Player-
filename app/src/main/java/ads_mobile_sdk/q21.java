package ads_mobile_sdk;

import com.bytedance.sdk.component.pglcrypt.PglCryptUtils;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class q21 extends m21 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f12747c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final jn1 f12748d;

    public /* synthetic */ q21(String r3) {
        this(r3, jn1.f7976a);
    }

    @Override // ads_mobile_sdk.m21
    public final jn1 a() {
        return this.f12748d;
    }

    public final String d() {
        return this.f12747c;
    }

    public final boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof q21) == true) goto L8;
        return false;
    L8:
        q21 r6 = (q21) r5;
        if (Intrinsics.c(this.f12747c, r6.f12747c) == true) goto L12;
        return false;
    L12:
        if (this.f12748d == r6.f12748d) goto L14;
        return false;
    L14:
        return true;
    }

    public final int hashCode() {
        int r3 = this.f12747c.hashCode() * 31;
        return this.f12748d.hashCode() + r3;
    }

    public final String toString() {
        return "MessageError(message=" + this.f12747c + ", internalErrorCode=" + this.f12748d + ")";
    }

    public q21(String r3, jn1 r4) {
        Intrinsics.h(r3, PglCryptUtils.KEY_MESSAGE);
        Intrinsics.h(r4, "internalErrorCode");
        super(r4, 0);
        this.f12747c = r3;
        this.f12748d = r4;
    }
}
