package com.inmobi.media;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.inmobi.media.qb, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public final class C3185qb {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f49068a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f49069b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f49070c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f49071d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f49072e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f49073f;

    public C3185qb(String r3, long r4, int r5, long r6, boolean r8, int r9) {
        Intrinsics.h(r3, "fileName");
        this.f49068a = r3;
        this.f49069b = r4;
        this.f49070c = r5;
        this.f49071d = r6;
        this.f49072e = r8;
        this.f49073f = r9;
    }

    public /* synthetic */ C3185qb(String r3, long r4, int r6, long r7, boolean r9, int r10, int r11) {
        if ((r11 & 4) == 0) goto L6;
        r6 = 0;
    L6:
        if ((r11 & 8) == 0) goto L9;
        r7 = 0;
    L9:
        if ((r11 & 16) == 0) goto L12;
        r9 = false;
    L12:
        if ((r11 & 32) == 0) goto L15;
        int r12 = 0;
    L16:
        this(r3, r4, r6, r7, r9, r12);
        return;
    L15:
        r12 = r10;
        goto L16
    }
}
