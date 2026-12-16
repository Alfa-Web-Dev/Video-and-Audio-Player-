package ads_mobile_sdk;

import com.google.android.gms.appset.AppSetIdInfo;
import kotlin.jvm.internal.Intrinsics;
import kotlin.time.Duration;

/* JADX INFO: loaded from: classes.dex */
public final class iv {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AppSetIdInfo f7377a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f7378b;

    public iv(AppSetIdInfo r3, long r4) {
        this.f7377a = r3;
        this.f7378b = r4;
    }

    public final boolean equals(Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof iv) == true) goto L8;
        return false;
    L8:
        iv r9 = (iv) r8;
        if (Intrinsics.c(this.f7377a, r9.f7377a) == true) goto L12;
        return false;
    L12:
        if (Duration.u(this.f7378b, r9.f7378b) == true) goto L14;
        return false;
    L14:
        return true;
    }

    public final int hashCode() {
        AppSetIdInfo r3 = this.f7377a;
        if (r3 != null) goto L5;
        int r4 = 0;
    L6:
        int r5 = Duration.K(this.f7378b);
        return r5 + (r4 * 31);
    L5:
        r4 = r3.hashCode();
        goto L6
    }

    public final String toString() {
        return "CachedAppSetIdInfo(appSetIdInfo=" + this.f7377a + ", timestamp=" + Duration.b0(this.f7378b) + ")";
    }
}
