package com.inmobi.media;

import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public final class W9 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final JSONObject f47641a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final JSONArray f47642b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C3185qb f47643c;

    public W9(JSONObject r3, JSONArray r4, C3185qb r5) {
        Intrinsics.h(r3, "vitals");
        Intrinsics.h(r4, "logs");
        Intrinsics.h(r5, "data");
        this.f47641a = r3;
        this.f47642b = r4;
        this.f47643c = r5;
    }

    public final boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof W9) == true) goto L8;
        return false;
    L8:
        W9 r6 = (W9) r5;
        if (Intrinsics.c(this.f47641a, r6.f47641a) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.f47642b, r6.f47642b) == true) goto L15;
        return false;
    L15:
        if (Intrinsics.c(this.f47643c, r6.f47643c) == true) goto L17;
        return false;
    L17:
        return true;
    }

    public final int hashCode() {
        int r3 = this.f47641a.hashCode() * 31;
        int r4 = (this.f47642b.hashCode() + r3) * 31;
        return this.f47643c.hashCode() + r4;
    }

    public final String toString() {
        return "IncompleteLogData(vitals=" + this.f47641a + ", logs=" + this.f47642b + ", data=" + this.f47643c + ")";
    }
}
