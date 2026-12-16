package ads_mobile_sdk;

import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class ek3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f3884a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p00 f3885b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List f3886c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public JsonObject f3887d;

    public ek3(ArrayList r3, p00 r4, ArrayList r5) {
        Intrinsics.h(r3, "adConfigurations");
        Intrinsics.h(r4, "commonConfiguration");
        Intrinsics.h(r5, "actions");
        this.f3884a = r3;
        this.f3885b = r4;
        this.f3886c = r5;
    }

    public final JsonObject a() {
        return this.f3887d;
    }

    public final boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof ek3) == true) goto L8;
        return false;
    L8:
        ek3 r6 = (ek3) r5;
        if (Intrinsics.c(this.f3884a, r6.f3884a) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.f3885b, r6.f3885b) == true) goto L15;
        return false;
    L15:
        if (Intrinsics.c(this.f3886c, r6.f3886c) == true) goto L17;
        return false;
    L17:
        return true;
    }

    public final int hashCode() {
        int r3 = this.f3884a.hashCode() * 31;
        int r4 = (this.f3885b.hashCode() + r3) * 31;
        return this.f3886c.hashCode() + r4;
    }

    public final String toString() {
        return "ServerResponse(adConfigurations=" + this.f3884a + ", commonConfiguration=" + this.f3885b + ", actions=" + this.f3886c + ")";
    }
}
