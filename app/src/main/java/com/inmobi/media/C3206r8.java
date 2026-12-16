package com.inmobi.media;

import java.util.ArrayList;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.inmobi.media.r8, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public final class C3206r8 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f49155a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Map f49156b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f49157c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f49158d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f49159e;

    public C3206r8(ArrayList r3, Map r4, String r5, String r6, boolean r7) {
        Intrinsics.h(r3, "omidTrackers");
        Intrinsics.h(r4, "macros");
        Intrinsics.h(r5, "customReferenceData");
        this.f49155a = r3;
        this.f49156b = r4;
        this.f49157c = r5;
        this.f49158d = r6;
        this.f49159e = r7;
    }

    public final boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof C3206r8) == true) goto L8;
        return false;
    L8:
        C3206r8 r6 = (C3206r8) r5;
        if (Intrinsics.c(this.f49155a, r6.f49155a) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.f49156b, r6.f49156b) == true) goto L15;
        return false;
    L15:
        if (Intrinsics.c(this.f49157c, r6.f49157c) == true) goto L18;
        return false;
    L18:
        if (Intrinsics.c(this.f49158d, r6.f49158d) == true) goto L21;
        return false;
    L21:
        if (this.f49159e == r6.f49159e) goto L23;
        return false;
    L23:
        return true;
    }

    public final int hashCode() {
        int r3 = this.f49155a.hashCode() * 31;
        int r4 = (this.f49156b.hashCode() + r3) * 31;
        int r5 = (this.f49157c.hashCode() + r4) * 31;
        String r6 = this.f49158d;
        if (r6 != null) goto L5;
        int r7 = 0;
    L6:
        int r8 = (r5 + r7) * 31;
        return Boolean.hashCode(this.f49159e) + r8;
    L5:
        r7 = r6.hashCode();
        goto L6
    }

    public final String toString() {
        return "HybridOmidInfo(omidTrackers=" + this.f49155a + ", macros=" + this.f49156b + ", customReferenceData=" + this.f49157c + ", contentUrl=" + this.f49158d + ", isolateVerificationScripts=" + this.f49159e + ")";
    }
}
