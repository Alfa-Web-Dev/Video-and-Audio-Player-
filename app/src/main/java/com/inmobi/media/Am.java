package com.inmobi.media;

import kotlin.enums.EnumEntriesKt;

/* JADX INFO: loaded from: classes5.dex */
public final enum Am extends Enum {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Am f46291b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Am f46292c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Am f46293d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Am f46294e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Am f46295f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ Am[] f46296g = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Y7 f46297a;

    static {
        Am r3 = new Am("UNKNOWN", 0, Y7.f47729b);
        f46291b = r3;
        Am r4 = new Am("MALFORMED_URL", 1, Y7.f47731d);
        f46292c = r4;
        Am r5 = new Am("TIMEOUT", 2, Y7.f47732e);
        Am r6 = new Am("NETWORK", 3, Y7.f47733f);
        f46293d = r6;
        Am r7 = new Am("NO_URL_FOUND", 4, Y7.f47734g);
        f46294e = r7;
        Am r8 = new Am("INVALID_STATE", 5, Y7.f47730c);
        f46295f = r8;
        Am[] r9 = {r3, r4, r5, r6, r7, r8};
        f46296g = r9;
        EnumEntriesKt.a(r9);
    }

    public Am(String r3, int r4, Y7 r5) {
        super(r3, r4);
        this.f46297a = r5;
    }

    public static Am valueOf(String r3) {
        return (Am) Enum.valueOf(Am.class, r3);
    }

    public static Am[] values() {
        return (Am[]) f46296g.clone();
    }
}
