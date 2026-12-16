package com.inmobi.media;

import android.util.SparseArray;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: loaded from: classes5.dex */
public final enum V1 extends Enum {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final U1 f47572b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final SparseArray f47573c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final V1 f47574d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final V1 f47575e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ V1[] f47576f = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f47577a;

    static {
        int r3 = 0;
        V1 r4 = new V1(0, 0, "UNKNOWN");
        f47574d = r4;
        V1 r5 = new V1(1, 1, "PLAYING");
        f47575e = r5;
        V1[] r6 = {r4, r5, new V1(2, 2, "PAUSED"), new V1(3, 3, "COMPLETED")};
        f47576f = r6;
        EnumEntriesKt.a(r6);
        f47572b = new U1();
        f47573c = new SparseArray();
        V1[] r7 = values();
        int r8 = r7.length;
    L3:
        if (r3 >= r8) goto L5;
        V1 r9 = r7[r3];
        f47573c.put(r9.f47577a, r9);
        r3 = r3 + 1;
        goto L3
    }

    public V1(int r3, int r4, String r5) {
        super(r5, r3);
        this.f47577a = r4;
    }

    public static V1 valueOf(String r3) {
        return (V1) Enum.valueOf(V1.class, r3);
    }

    public static V1[] values() {
        return (V1[]) f47576f.clone();
    }
}
