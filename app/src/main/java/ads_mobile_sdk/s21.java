package ads_mobile_sdk;

import com.bytedance.sdk.component.pglcrypt.PglCryptUtils;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class s21 extends m21 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f14140c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Throwable f14141d;

    public /* synthetic */ s21(String r3) {
        this(r3, null);
    }

    @Override // ads_mobile_sdk.m21
    public final Throwable b() {
        return this.f14141d;
    }

    public final String d() {
        return this.f14140c;
    }

    public final boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof s21) == true) goto L8;
        return false;
    L8:
        s21 r6 = (s21) r5;
        if (Intrinsics.c(this.f14140c, r6.f14140c) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.f14141d, r6.f14141d) == true) goto L14;
        return false;
    L14:
        return true;
    }

    public final int hashCode() {
        int r3 = this.f14140c.hashCode() * 31;
        Throwable r4 = this.f14141d;
        if (r4 != null) goto L5;
        int r5 = 0;
    L7:
        return r3 + r5;
    L5:
        r5 = r4.hashCode();
        goto L7
    }

    public final String toString() {
        return "NonRetryableNetworkError(message=" + this.f14140c + ", exception=" + this.f14141d + ")";
    }

    public s21(String r3, Throwable r4) {
        Intrinsics.h(r3, PglCryptUtils.KEY_MESSAGE);
        super(jn1.f7980e, 0);
        this.f14140c = r3;
        this.f14141d = r4;
    }
}
