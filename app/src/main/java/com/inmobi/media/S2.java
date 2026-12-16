package com.inmobi.media;

import java.util.Map;
import java.util.Random;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class S2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f47387a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f47388b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Map f47389c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f47390d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f47391e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f47392f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f47393g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final long f47394h;

    public S2(int r3, String r4, Map r5, boolean r6, boolean r7, int r8, long r9, long r10) {
        Intrinsics.h(r4, "url");
        this.f47387a = r3;
        this.f47388b = r4;
        this.f47389c = r5;
        this.f47390d = r6;
        this.f47391e = r7;
        this.f47392f = r8;
        this.f47393g = r9;
        this.f47394h = r10;
    }

    public /* synthetic */ S2(String r14, boolean r15, boolean r16, int r17, int r18) {
        this(new Random().nextInt() & Integer.MAX_VALUE, r14, null, r15, r16, r17, System.currentTimeMillis(), System.currentTimeMillis());
    }
}
