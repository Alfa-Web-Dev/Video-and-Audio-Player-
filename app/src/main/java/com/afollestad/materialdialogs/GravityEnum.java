package com.afollestad.materialdialogs;

import androidx.core.view.GravityCompat;

/* JADX INFO: loaded from: classes2.dex */
public final enum GravityEnum extends Enum<GravityEnum> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final GravityEnum f22205a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final GravityEnum f22206b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final GravityEnum f22207c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final boolean f22208d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final /* synthetic */ GravityEnum[] f22209e = null;

    /* JADX INFO: renamed from: com.afollestad.materialdialogs.GravityEnum$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f22210a = null;

        static {
            int[] r3 = new int[GravityEnum.values().length];
            f22210a = r3;
            r3[GravityEnum.f22205a.ordinal()] = 1;     // Catch: NoSuchFieldError -> L7
        L10:
            f22210a[GravityEnum.f22206b.ordinal()] = 2;     // Catch: NoSuchFieldError -> L8
        L12:
            f22210a[GravityEnum.f22207c.ordinal()] = 3;     // Catch: NoSuchFieldError -> L9
            return;
        }
    }

    static {
        GravityEnum r3 = new GravityEnum("START", 0);
        f22205a = r3;
        GravityEnum r4 = new GravityEnum("CENTER", 1);
        f22206b = r4;
        GravityEnum r5 = new GravityEnum("END", 2);
        f22207c = r5;
        f22209e = new GravityEnum[]{r3, r4, r5};
        f22208d = true;
    }

    private GravityEnum(String r3, int r4) {
        super(r3, r4);
    }

    public static GravityEnum valueOf(String r3) {
        return (GravityEnum) Enum.valueOf(GravityEnum.class, r3);
    }

    public static GravityEnum[] values() {
        return (GravityEnum[]) f22209e.clone();
    }

    public int d() {
        int r3 = AnonymousClass1.f22210a[ordinal()];
        if (r3 == 1) goto L17;
        if (r3 == 2) goto L15;
        if (r3 != 3) goto L14;
        if (f22208d == false) goto L11;
        return GravityCompat.END;
    L11:
        return 5;
    L14:
        throw new IllegalStateException("Invalid gravity constant");
    L15:
        return 1;
    L17:
        if (f22208d == false) goto L20;
        return 8388611;
    L20:
        return 3;
    }

    public int h() {
        int r3 = AnonymousClass1.f22210a[ordinal()];
        if (r3 != 2) goto L5;
        return 4;
    L5:
        if (r3 == 3) goto L8;
        return 5;
    L8:
        return 6;
    }
}
