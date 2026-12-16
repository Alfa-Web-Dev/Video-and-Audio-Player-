package ads_mobile_sdk;

import com.google.gson.JsonObject;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class ck3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f2170a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final JsonObject f2171b;

    public ck3(JsonObject r3, String r4) {
        Intrinsics.h(r4, "name");
        this.f2170a = r4;
        this.f2171b = r3;
    }

    public final boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof ck3) == true) goto L8;
        return false;
    L8:
        ck3 r6 = (ck3) r5;
        if (Intrinsics.c(this.f2170a, r6.f2170a) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.f2171b, r6.f2171b) == true) goto L14;
        return false;
    L14:
        return true;
    }

    public final int hashCode() {
        int r3 = this.f2170a.hashCode() * 31;
        JsonObject r4 = this.f2171b;
        if (r4 != null) goto L5;
        int r5 = 0;
    L7:
        return r3 + r5;
    L5:
        r5 = r4.hashCode();
        goto L7
    }

    public final String toString() {
        return "Action(name=" + this.f2170a + ", info=" + this.f2171b + ")";
    }
}
