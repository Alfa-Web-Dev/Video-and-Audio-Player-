package ads_mobile_sdk;

import com.bytedance.sdk.component.pglcrypt.PglCryptUtils;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class t21 extends m21 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f15022c;

    public t21(String r3) {
        Intrinsics.h(r3, PglCryptUtils.KEY_MESSAGE);
        super(jn1.f7980e, 0);
        this.f15022c = r3;
    }

    public final String d() {
        return this.f15022c;
    }

    public final boolean equals(Object r4) {
        if (this != r4) goto L6;
        return true;
    L6:
        if ((r4 instanceof t21) == true) goto L9;
        return false;
    L9:
        if (Intrinsics.c(this.f15022c, ((t21) r4).f15022c) == true) goto L11;
        return false;
    L11:
        return true;
    }

    public final int hashCode() {
        return this.f15022c.hashCode();
    }

    public final String toString() {
        return "RedirectLimitError(message=" + this.f15022c + ")";
    }
}
