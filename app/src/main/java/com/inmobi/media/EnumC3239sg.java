package com.inmobi.media;

import kotlin.enums.EnumEntriesKt;

/* JADX INFO: renamed from: com.inmobi.media.sg, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public final enum EnumC3239sg extends Enum {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final EnumC3239sg f49233a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final EnumC3239sg f49234b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final EnumC3239sg f49235c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final EnumC3239sg f49236d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final EnumC3239sg f49237e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final EnumC3239sg f49238f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final EnumC3239sg f49239g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final EnumC3239sg f49240h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ EnumC3239sg[] f49241i = null;

    static {
        EnumC3239sg r3 = new EnumC3239sg("STATE_INITIALIZED", 0);
        f49233a = r3;
        EnumC3239sg r4 = new EnumC3239sg("STATE_PREPARING", 1);
        f49234b = r4;
        EnumC3239sg r5 = new EnumC3239sg("STATE_PREPARED", 2);
        f49235c = r5;
        EnumC3239sg r6 = new EnumC3239sg("STATE_PLAYING", 3);
        f49236d = r6;
        EnumC3239sg r7 = new EnumC3239sg("STATE_PAUSED", 4);
        f49237e = r7;
        EnumC3239sg r8 = new EnumC3239sg("STATE_PLAYBACK_COMPLETED", 5);
        f49238f = r8;
        EnumC3239sg r9 = new EnumC3239sg("STATE_ERROR", 6);
        f49239g = r9;
        EnumC3239sg r10 = new EnumC3239sg("STATE_DESTROYED", 7);
        f49240h = r10;
        EnumC3239sg[] r11 = {r3, r4, r5, r6, r7, r8, r9, r10};
        f49241i = r11;
        EnumEntriesKt.a(r11);
    }

    public EnumC3239sg(String r3, int r4) {
        super(r3, r4);
    }

    public static EnumC3239sg valueOf(String r3) {
        return (EnumC3239sg) Enum.valueOf(EnumC3239sg.class, r3);
    }

    public static EnumC3239sg[] values() {
        return (EnumC3239sg[]) f49241i.clone();
    }
}
