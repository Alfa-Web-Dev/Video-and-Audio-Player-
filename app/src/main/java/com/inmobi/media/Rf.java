package com.inmobi.media;

import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class Rf {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f47361a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f47362b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Map f47363c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f47364d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f47365e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f47366f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f47367g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f47368h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final long f47369i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Long f47370j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final C2943gi f47371k;

    public Rf(String r3, String r4, Map r5, boolean r6, String r7, boolean r8, int r9, String r10, long r11, Long r12, C2943gi r13) {
        Intrinsics.h(r3, "url");
        Intrinsics.h(r4, "id");
        Intrinsics.h(r5, "headers");
        Intrinsics.h(r7, HandleInvocationsFromAdViewer.KEY_DOWNLOAD_PRIORITY);
        Intrinsics.h(r10, "ownerId");
        this.f47361a = r3;
        this.f47362b = r4;
        this.f47363c = r5;
        this.f47364d = r6;
        this.f47365e = r7;
        this.f47366f = r8;
        this.f47367g = r9;
        this.f47368h = r10;
        this.f47369i = r11;
        this.f47370j = r12;
        this.f47371k = r13;
    }

    public final boolean equals(Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof Rf) == true) goto L8;
        return false;
    L8:
        Rf r9 = (Rf) r8;
        if (Intrinsics.c(this.f47361a, r9.f47361a) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.f47362b, r9.f47362b) == true) goto L15;
        return false;
    L15:
        if (Intrinsics.c(this.f47363c, r9.f47363c) == true) goto L18;
        return false;
    L18:
        if (this.f47364d == r9.f47364d) goto L21;
        return false;
    L21:
        if (Intrinsics.c(this.f47365e, r9.f47365e) == true) goto L24;
        return false;
    L24:
        if (this.f47366f == r9.f47366f) goto L27;
        return false;
    L27:
        if (this.f47367g == r9.f47367g) goto L30;
        return false;
    L30:
        if (Intrinsics.c(this.f47368h, r9.f47368h) == true) goto L33;
        return false;
    L33:
        if (this.f47369i == r9.f47369i) goto L36;
        return false;
    L36:
        if (Intrinsics.c(this.f47370j, r9.f47370j) == true) goto L39;
        return false;
    L39:
        if (Intrinsics.c(this.f47371k, r9.f47371k) == true) goto L41;
        return false;
    L41:
        return true;
    }

    public final int hashCode() {
        int r3 = (Long.hashCode(this.f47369i) + ((this.f47368h.hashCode() + AbstractC2917fi.a(this.f47367g, (Boolean.hashCode(this.f47366f) + ((this.f47365e.hashCode() + ((Boolean.hashCode(this.f47364d) + ((this.f47363c.hashCode() + ((this.f47362b.hashCode() + (this.f47361a.hashCode() * 31)) * 31)) * 31)) * 31)) * 31)) * 31, 31)) * 31)) * 31;
        Long r4 = this.f47370j;
        int r5 = 0;
        if (r4 != null) goto L5;
        int r6 = 0;
    L6:
        int r7 = (r3 + r6) * 31;
        C2943gi r8 = this.f47371k;
        if (r8 == null) goto L11;
        r5 = r8.hashCode();
    L11:
        return r7 + r5;
    L5:
        r6 = r4.hashCode();
        goto L6
    }

    public final String toString() {
        return "Ping(url=" + this.f47361a + ", id=" + this.f47362b + ", headers=" + this.f47363c + ", allowRedirects=" + this.f47364d + ", priority=" + this.f47365e + ", ackRequired=" + this.f47366f + ", retryCount=" + this.f47367g + ", ownerId=" + this.f47368h + ", createdAt=" + this.f47369i + ", retryAfterTimestamp=" + this.f47370j + ", telemetryData=" + this.f47371k + ")";
    }
}
