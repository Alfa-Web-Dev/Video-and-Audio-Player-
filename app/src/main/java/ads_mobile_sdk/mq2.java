package ads_mobile_sdk;

import com.google.gson.JsonObject;
import kotlin.jvm.internal.Intrinsics;
import kotlin.time.Duration;

/* JADX INFO: loaded from: classes.dex */
public final class mq2 implements oq2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final JsonObject f10435a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f10436b;

    public mq2(JsonObject r3, long r4) {
        Intrinsics.h(r3, "cachedResponse");
        this.f10435a = r3;
        this.f10436b = r4;
    }

    public final boolean equals(Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof mq2) == true) goto L8;
        return false;
    L8:
        mq2 r9 = (mq2) r8;
        if (Intrinsics.c(this.f10435a, r9.f10435a) == true) goto L12;
        return false;
    L12:
        if (Duration.u(this.f10436b, r9.f10436b) == true) goto L14;
        return false;
    L14:
        return true;
    }

    public final int hashCode() {
        int r3 = this.f10435a.hashCode() * 31;
        return Duration.K(this.f10436b) + r3;
    }

    public final String toString() {
        return "Filled(cachedResponse=" + this.f10435a + ", latency=" + Duration.b0(this.f10436b) + ")";
    }
}
