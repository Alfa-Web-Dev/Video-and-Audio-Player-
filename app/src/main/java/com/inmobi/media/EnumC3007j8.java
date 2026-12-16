package com.inmobi.media;

import kotlin.enums.EnumEntriesKt;

/* JADX INFO: renamed from: com.inmobi.media.j8, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public final enum EnumC3007j8 extends Enum {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ EnumC3007j8[] f48503a = null;

    static {
        EnumC3007j8[] r3 = {new EnumC3007j8("LOADING", 0, "loading"), new EnumC3007j8("PLAYING", 1, "playing"), new EnumC3007j8("PAUSED", 2, "paused"), new EnumC3007j8("STOPPED", 3, "stopped"), new EnumC3007j8("FAILED", 4, "failed"), new EnumC3007j8("READY", 5, "ready")};
        f48503a = r3;
        EnumEntriesKt.a(r3);
    }

    public EnumC3007j8(String r3, int r4, String r5) {
        super(r3, r4);
    }

    public static EnumC3007j8 valueOf(String r3) {
        return (EnumC3007j8) Enum.valueOf(EnumC3007j8.class, r3);
    }

    public static EnumC3007j8[] values() {
        return (EnumC3007j8[]) f48503a.clone();
    }
}
