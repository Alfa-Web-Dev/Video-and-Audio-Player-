package com.inmobi.media;

import android.content.Context;
import com.inmobi.ads.InMobiNative;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.inmobi.media.dd, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public final class C2861dd implements ro {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Jg f48141a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Rg f48142b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Hc f48143c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Gc f48144d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public C2810be f48145e;

    public C2861dd(InMobiNative r3, Context r4, long r5) {
        Intrinsics.h(r3, "inMobiNative");
        Intrinsics.h(r4, "context");
        Jg r6 = new Jg();
        r6.f46844a = r5;
        this.f48141a = r6;
        C2835cd r7 = new C2835cd(this);
        Rg r8 = new Rg();
        this.f48142b = r8;
        Hc r9 = new Hc(r3, r8, r7);
        this.f48143c = r9;
        this.f48144d = new Gc(r4, r6, r9);
    }

    @Override // com.inmobi.media.ro
    public final String a(double r3) {
        return this.f48144d.a(r3);
    }

    @Override // com.inmobi.media.ro
    public final String a(int r3, double r4) {
        return this.f48144d.a(r3, r4);
    }
}
