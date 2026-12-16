package com.inmobi.media;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class Yj {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f47767a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f47768b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f47769c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f47770d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f47771e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final List f47772f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final double f47773g;

    public Yj(boolean r3, boolean r4, boolean r5, boolean r6, boolean r7, List r8, double r9) {
        Intrinsics.h(r8, "priorityEventsList");
        this.f47767a = r3;
        this.f47768b = r4;
        this.f47769c = r5;
        this.f47770d = r6;
        this.f47771e = r7;
        this.f47772f = r8;
        this.f47773g = r9;
    }

    public final boolean equals(Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof Yj) == true) goto L8;
        return false;
    L8:
        Yj r9 = (Yj) r8;
        if (this.f47767a == r9.f47767a) goto L12;
        return false;
    L12:
        if (this.f47768b == r9.f47768b) goto L15;
        return false;
    L15:
        if (this.f47769c == r9.f47769c) goto L18;
        return false;
    L18:
        if (this.f47770d == r9.f47770d) goto L21;
        return false;
    L21:
        if (this.f47771e == r9.f47771e) goto L24;
        return false;
    L24:
        if (Intrinsics.c(this.f47772f, r9.f47772f) == true) goto L27;
        return false;
    L27:
        if (Double.compare(this.f47773g, r9.f47773g) == 0) goto L29;
        return false;
    L29:
        return true;
    }

    public final int hashCode() {
        int r3 = Boolean.hashCode(this.f47767a) * 31;
        int r4 = (Boolean.hashCode(this.f47768b) + r3) * 31;
        int r5 = (Boolean.hashCode(this.f47769c) + r4) * 31;
        int r6 = (Boolean.hashCode(this.f47770d) + r5) * 31;
        int r7 = (Boolean.hashCode(this.f47771e) + r6) * 31;
        int r8 = (this.f47772f.hashCode() + r7) * 31;
        return Double.hashCode(this.f47773g) + r8;
    }

    public final String toString() {
        return "TelemetryConfigMetaData(isTelemetryEnabled=" + this.f47767a + ", isImageEnabled=" + this.f47768b + ", isGIFEnabled=" + this.f47769c + ", isVideoEnabled=" + this.f47770d + ", isGeneralEventsDisabled=" + this.f47771e + ", priorityEventsList=" + this.f47772f + ", samplingFactor=" + this.f47773g + ")";
    }
}
