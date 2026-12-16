package com.inmobi.media;

/* JADX INFO: renamed from: com.inmobi.media.nc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public final class C3111nc {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f48795a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f48796b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f48797c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Integer f48798d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Integer f48799e;

    public C3111nc(int r3, int r4, int r5, Integer r6, Integer r7) {
        this.f48795a = r3;
        this.f48796b = r4;
        this.f48797c = r5;
        this.f48798d = r6;
        this.f48799e = r7;
    }

    public /* synthetic */ C3111nc(int r8, int r9, int r10, Integer r11, int r12) {
        if ((r12 & 8) == 0) goto L6;
        Integer r5 = 0;
    L7:
        this(r8, r9, r10, r5, 0);
        return;
    L6:
        r5 = r11;
        goto L7
    }
}
