package com.vungle.ads.internal;

import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.Json;

/* JADX INFO: loaded from: classes6.dex */
public abstract enum h extends Enum {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final e f80584a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final d f80585b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final g f80586c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final f f80587d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final c f80588e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final b f80589f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final a f80590g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ h[] f80591h = null;

    static {
        e r3 = new e();
        f80584a = r3;
        d r4 = new d();
        f80585b = r4;
        g r5 = new g();
        f80586c = r5;
        f r6 = new f();
        f80587d = r6;
        c r7 = new c();
        f80588e = r7;
        b r8 = new b();
        f80589f = r8;
        a r9 = new a();
        f80590g = r9;
        f80591h = new h[]{r3, r4, r5, r6, r7, r8, r9};
    }

    public /* synthetic */ h(String r3, int r4, int r5) {
        this(r3, r4);
    }

    public static h valueOf(String r3) {
        return (h) Enum.valueOf(h.class, r3);
    }

    public static h[] values() {
        return (h[]) f80591h.clone();
    }

    public final boolean a() {
        return CollectionsKt.q(new h[]{f80589f, f80590g}).contains(this);
    }

    public abstract boolean a(h r3);

    public final h b(h r4) {
        Intrinsics.h(r4, "adState");
        if (this != r4) goto L5;
    L7:
        return r4;
    L5:
        if (a(r4) == true) goto L7;
        StringBuilder r3 = com.iab.omid.library.vungle.internal.l.a("Cannot transition from ");
        r3.append(name());
        r3.append(" to ");
        r3.append(r4.name());
        String r5 = r3.toString();
        Json r6 = r.f81219o;
        boolean r7 = com.vungle.ads.internal.util.v.f81488a;
        com.vungle.ads.internal.util.u.a("AdInternal", "Illegal state transition", new IllegalStateException(r5));
        goto L7
    }

    public h(String r3, int r4) {
        super(r3, r4);
    }
}
