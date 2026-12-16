package com.iab.omid.library.vungle.attestation;

import com.rocks.smartplaylist.data.SmartPlaylistEntity;

/* JADX INFO: loaded from: classes5.dex */
public final enum h extends Enum<h> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final h f46035b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final h f46036c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final /* synthetic */ h[] f46037d = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f46038a;

    static {
        f46035b = new h(SmartPlaylistEntity.ORIGIN_NATIVE, 0, SmartPlaylistEntity.ORIGIN_NATIVE);
        f46036c = new h("WEB", 1, "WEB");
        f46037d = a();
    }

    private h(String r3, int r4, String r5) {
        super(r3, r4);
        this.f46038a = r5;
    }

    private static /* synthetic */ h[] a() {
        return new h[]{f46035b, f46036c};
    }

    public static h valueOf(String r3) {
        return (h) Enum.valueOf(h.class, r3);
    }

    public static h[] values() {
        return (h[]) f46037d.clone();
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.f46038a;
    }
}
