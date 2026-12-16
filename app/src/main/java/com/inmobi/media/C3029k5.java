package com.inmobi.media;

import android.content.Context;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.inmobi.media.k5, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public final class C3029k5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f48557a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f48558b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f48559c;

    public C3029k5(Context r3, ArrayList r4, int r5) {
        Intrinsics.h("com.im_11.1.0.db", "name");
        Intrinsics.h(r4, "tableInfos");
        this.f48557a = r3;
        this.f48558b = r4;
        this.f48559c = r5;
    }

    public final boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof C3029k5) == true) goto L8;
        return false;
    L8:
        C3029k5 r6 = (C3029k5) r5;
        if (Intrinsics.c(this.f48557a, r6.f48557a) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c("com.im_11.1.0.db", "com.im_11.1.0.db") == true) goto L15;
        return false;
    L15:
        if (Intrinsics.c(this.f48558b, r6.f48558b) == true) goto L18;
        return false;
    L18:
        if (this.f48559c == r6.f48559c) goto L21;
        return false;
    L21:
        if (Intrinsics.c(null, null) == true) goto L23;
        return false;
    L23:
        return true;
    }

    public final int hashCode() {
        Context r3 = this.f48557a;
        if (r3 != null) goto L5;
        int r4 = 0;
    L7:
        return AbstractC2917fi.a(this.f48559c, (this.f48558b.hashCode() + AbstractC2917fi.a(1, ((r4 * 31) - 2016312295) * 31, 31)) * 31, 31);
    L5:
        r4 = r3.hashCode();
        goto L7
    }

    public final String toString() {
        return "DatabaseConfig(context=" + this.f48557a + ", name=com.im_11.1.0.db, version=1, tableInfos=" + this.f48558b + ", journalMode=" + this.f48559c + ", transactionExecutor=null)";
    }
}
