package com.inmobi.media;

import kotlin.enums.EnumEntriesKt;

/* JADX INFO: loaded from: classes5.dex */
public final enum Wf extends Enum {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Wf f47654a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Wf f47655b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ Wf[] f47656c = null;

    static {
        Wf r3 = new Wf("STOPPED", 0);
        f47654a = r3;
        Wf r4 = new Wf("STARTED", 1);
        f47655b = r4;
        Wf[] r5 = {r3, r4};
        f47656c = r5;
        EnumEntriesKt.a(r5);
    }

    public Wf(String r3, int r4) {
        super(r3, r4);
    }

    public static Wf valueOf(String r3) {
        return (Wf) Enum.valueOf(Wf.class, r3);
    }

    public static Wf[] values() {
        return (Wf[]) f47656c.clone();
    }
}
