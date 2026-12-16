package com.inmobi.media;

import kotlin.enums.EnumEntriesKt;

/* JADX INFO: renamed from: com.inmobi.media.ak, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public final enum EnumC2790ak extends Enum {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final EnumC2790ak f47917a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final EnumC2790ak f47918b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ EnumC2790ak[] f47919c = null;

    static {
        EnumC2790ak r3 = new EnumC2790ak("SDK", 0);
        f47917a = r3;
        EnumC2790ak r4 = new EnumC2790ak("TEMPLATE", 1);
        f47918b = r4;
        EnumC2790ak[] r5 = {r3, r4};
        f47919c = r5;
        EnumEntriesKt.a(r5);
    }

    public EnumC2790ak(String r3, int r4) {
        super(r3, r4);
    }

    public static EnumC2790ak valueOf(String r3) {
        return (EnumC2790ak) Enum.valueOf(EnumC2790ak.class, r3);
    }

    public static EnumC2790ak[] values() {
        return (EnumC2790ak[]) f47919c.clone();
    }
}
