package com.inmobi.media;

import kotlin.enums.EnumEntriesKt;

/* JADX INFO: loaded from: classes5.dex */
public final enum Y7 extends Enum {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Y7 f47729b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Y7 f47730c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Y7 f47731d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Y7 f47732e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Y7 f47733f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Y7 f47734g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ Y7[] f47735h = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final short f47736a;

    static {
        Y7 r3 = new Y7("UNDEFINED_ERROR", 0, 10001);
        f47729b = r3;
        Y7 r4 = new Y7("INVALID_STATE", 1, 10002);
        f47730c = r4;
        Y7 r5 = new Y7("MALFORMED_URL", 2, 10003);
        f47731d = r5;
        Y7 r6 = new Y7("TIMEOUT", 3, 10004);
        f47732e = r6;
        Y7 r7 = new Y7("NETWORK", 4, 10005);
        f47733f = r7;
        Y7 r8 = new Y7("NO_URL_FOUND", 5, 10006);
        f47734g = r8;
        Y7[] r9 = {r3, r4, r5, r6, r7, r8};
        f47735h = r9;
        EnumEntriesKt.a(r9);
    }

    public Y7(String r3, int r4, short r5) {
        super(r3, r4);
        this.f47736a = r5;
    }

    public static Y7 valueOf(String r3) {
        return (Y7) Enum.valueOf(Y7.class, r3);
    }

    public static Y7[] values() {
        return (Y7[]) f47735h.clone();
    }
}
