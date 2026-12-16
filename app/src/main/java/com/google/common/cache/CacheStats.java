package com.google.common.cache;

import com.google.common.annotations.GwtCompatible;
import com.google.common.base.MoreObjects;
import com.google.common.base.Objects;
import com.google.common.base.Preconditions;

/* JADX INFO: loaded from: classes4.dex */
@ElementTypesAreNonnullByDefault
@GwtCompatible
public final class CacheStats {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f35902a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f35903b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f35904c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long f35905d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final long f35906e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final long f35907f;

    public CacheStats(long r19, long r21, long r23, long r25, long r27, long r29) {
        boolean r16 = false;
        if (r19 < 0) goto L5;
        boolean r15 = true;
    L6:
        Preconditions.d(r15);
        if (r21 < 0) goto L9;
        boolean r17 = true;
    L10:
        Preconditions.d(r17);
        if (r23 < 0) goto L13;
        boolean r18 = true;
    L14:
        Preconditions.d(r18);
        if (r25 < 0) goto L17;
        boolean r110 = true;
    L18:
        Preconditions.d(r110);
        if (r27 < 0) goto L21;
        boolean r111 = true;
    L22:
        Preconditions.d(r111);
        if (r29 < 0) goto L25;
        r16 = true;
    L25:
        Preconditions.d(r16);
        this.f35902a = r19;
        this.f35903b = r21;
        this.f35904c = r23;
        this.f35905d = r25;
        this.f35906e = r27;
        this.f35907f = r29;
        return;
    L21:
        r111 = false;
        goto L22
    L17:
        r110 = false;
        goto L18
    L13:
        r18 = false;
        goto L14
    L9:
        r17 = false;
        goto L10
    L5:
        r15 = false;
        goto L6
    }

    public boolean equals(Object r7) {
        if ((r7 instanceof CacheStats) == false) goto L18;
        CacheStats r8 = (CacheStats) r7;
        if (this.f35902a != r8.f35902a) goto L18;
        if (this.f35903b != r8.f35903b) goto L18;
        if (this.f35904c != r8.f35904c) goto L18;
        if (this.f35905d != r8.f35905d) goto L18;
        if (this.f35906e != r8.f35906e) goto L18;
        if (this.f35907f != r8.f35907f) goto L18;
        return true;
    L18:
        return false;
    }

    public int hashCode() {
        return Objects.b(new Object[]{Long.valueOf(this.f35902a), Long.valueOf(this.f35903b), Long.valueOf(this.f35904c), Long.valueOf(this.f35905d), Long.valueOf(this.f35906e), Long.valueOf(this.f35907f)});
    }

    public String toString() {
        return MoreObjects.c(this).c("hitCount", this.f35902a).c("missCount", this.f35903b).c("loadSuccessCount", this.f35904c).c("loadExceptionCount", this.f35905d).c("totalLoadTime", this.f35906e).c("evictionCount", this.f35907f).toString();
    }
}
