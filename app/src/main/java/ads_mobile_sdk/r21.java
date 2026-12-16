package ads_mobile_sdk;

import com.bytedance.sdk.component.pglcrypt.PglCryptUtils;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class r21 extends m21 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f13485c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f13486d;

    public /* synthetic */ r21(String r3, int r4) {
        if ((r4 & 1) == 0) goto L5;
        r3 = ft0.f5015c.d();
    L5:
        this(r3, false);
    }

    public final String d() {
        return this.f13485c;
    }

    public final boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof r21) == true) goto L8;
        return false;
    L8:
        r21 r6 = (r21) r5;
        if (Intrinsics.c(this.f13485c, r6.f13485c) == true) goto L12;
        return false;
    L12:
        if (this.f13486d == r6.f13486d) goto L14;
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
        int r3 = this.f13485c.hashCode() * 31;
        boolean r4 = this.f13486d;
        ?? r5 = r4;
        if (r4 == false) goto L6;
        r5 = 1;
    L6:
        return r3 + r5;
    }

    public final String toString() {
        return "NoFillError(message=" + this.f13485c + ", isThrottled=" + this.f13486d + ")";
    }

    public r21(String r3, boolean r4) {
        Intrinsics.h(r3, PglCryptUtils.KEY_MESSAGE);
        super(jn1.f7978c, 0);
        this.f13485c = r3;
        this.f13486d = r4;
    }
}
