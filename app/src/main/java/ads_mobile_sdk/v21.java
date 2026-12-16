package ads_mobile_sdk;

import com.bytedance.sdk.component.pglcrypt.PglCryptUtils;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.TimeoutCancellationException;

/* JADX INFO: loaded from: classes.dex */
public final class v21 extends m21 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f16432c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Throwable f16433d;

    public v21(String r3, Throwable r4) {
        Intrinsics.h(r3, PglCryptUtils.KEY_MESSAGE);
        super(jn1.f7986k, 0);
        this.f16432c = r3;
        this.f16433d = r4;
    }

    @Override // ads_mobile_sdk.m21
    public final Throwable b() {
        return this.f16433d;
    }

    public final String d() {
        return this.f16432c;
    }

    public final boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof v21) == true) goto L8;
        return false;
    L8:
        v21 r6 = (v21) r5;
        if (Intrinsics.c(this.f16432c, r6.f16432c) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.f16433d, r6.f16433d) == true) goto L14;
        return false;
    L14:
        return true;
    }

    public final int hashCode() {
        int r3 = this.f16432c.hashCode() * 31;
        Throwable r4 = this.f16433d;
        if (r4 != null) goto L5;
        int r5 = 0;
    L7:
        return r3 + r5;
    L5:
        r5 = r4.hashCode();
        goto L7
    }

    public final String toString() {
        return "TimeoutError(message=" + this.f16432c + ", exception=" + this.f16433d + ")";
    }

    public /* synthetic */ v21(TimeoutCancellationException r3, int r4) {
        String r5 = ft0.f5016d.d();
        if ((r4 & 2) == 0) goto L5;
        r3 = null;
    L5:
        this(r5, r3);
    }
}
