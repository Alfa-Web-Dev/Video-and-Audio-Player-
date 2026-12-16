package com.google.android.datatransport.cct.internal;

import android.util.SparseArray;

/* JADX INFO: loaded from: classes3.dex */
public final enum QosTier extends Enum<QosTier> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final QosTier f33022b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final QosTier f33023c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final QosTier f33024d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final QosTier f33025e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final QosTier f33026f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final QosTier f33027g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final SparseArray f33028h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final /* synthetic */ QosTier[] f33029i = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f33030a;

    static {
        QosTier r3 = new QosTier("DEFAULT", 0, 0);
        f33022b = r3;
        QosTier r4 = new QosTier("UNMETERED_ONLY", 1, 1);
        f33023c = r4;
        QosTier r5 = new QosTier("UNMETERED_OR_DAILY", 2, 2);
        f33024d = r5;
        QosTier r6 = new QosTier("FAST_IF_RADIO_AWAKE", 3, 3);
        f33025e = r6;
        QosTier r7 = new QosTier("NEVER", 4, 4);
        f33026f = r7;
        QosTier r8 = new QosTier("UNRECOGNIZED", 5, -1);
        f33027g = r8;
        f33029i = new QosTier[]{r3, r4, r5, r6, r7, r8};
        SparseArray r11 = new SparseArray();
        f33028h = r11;
        r11.put(0, r3);
        r11.put(1, r4);
        r11.put(2, r5);
        r11.put(3, r6);
        r11.put(4, r7);
        r11.put(-1, r8);
    }

    private QosTier(String r3, int r4, int r5) {
        super(r3, r4);
        this.f33030a = r5;
    }

    public static QosTier valueOf(String r3) {
        return (QosTier) Enum.valueOf(QosTier.class, r3);
    }

    public static QosTier[] values() {
        return (QosTier[]) f33029i.clone();
    }
}
