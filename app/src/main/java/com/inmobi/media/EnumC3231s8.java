package com.inmobi.media;

import com.google.android.gms.cast.MediaError;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: renamed from: com.inmobi.media.s8, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public final enum EnumC3231s8 extends Enum {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final EnumC3231s8 f49208a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final EnumC3231s8 f49209b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final EnumC3231s8 f49210c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final EnumC3231s8 f49211d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final EnumC3231s8 f49212e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final EnumC3231s8 f49213f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final EnumC3231s8 f49214g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final EnumC3231s8 f49215h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final EnumC3231s8 f49216i = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final /* synthetic */ EnumC3231s8[] f49217j = null;

    static {
        EnumC3231s8 r3 = new EnumC3231s8("INIT", 0);
        f49208a = r3;
        EnumC3231s8 r4 = new EnumC3231s8("LOADING", 1);
        f49209b = r4;
        EnumC3231s8 r5 = new EnumC3231s8("LOADED", 2);
        f49210c = r5;
        EnumC3231s8 r6 = new EnumC3231s8(MediaError.ERROR_TYPE_LOAD_FAILED, 3);
        f49211d = r6;
        EnumC3231s8 r7 = new EnumC3231s8("PLAYING", 4);
        f49212e = r7;
        EnumC3231s8 r8 = new EnumC3231s8("PAUSED", 5);
        f49213f = r8;
        EnumC3231s8 r9 = new EnumC3231s8("COMPLETED", 6);
        f49214g = r9;
        EnumC3231s8 r10 = new EnumC3231s8(MediaError.ERROR_TYPE_ERROR, 7);
        f49215h = r10;
        EnumC3231s8 r11 = new EnumC3231s8("DESTROYED", 8);
        f49216i = r11;
        EnumC3231s8[] r12 = {r3, r4, r5, r6, r7, r8, r9, r10, r11};
        f49217j = r12;
        EnumEntriesKt.a(r12);
    }

    public EnumC3231s8(String r3, int r4) {
        super(r3, r4);
    }

    public static EnumC3231s8 valueOf(String r3) {
        return (EnumC3231s8) Enum.valueOf(EnumC3231s8.class, r3);
    }

    public static EnumC3231s8[] values() {
        return (EnumC3231s8[]) f49217j.clone();
    }
}
