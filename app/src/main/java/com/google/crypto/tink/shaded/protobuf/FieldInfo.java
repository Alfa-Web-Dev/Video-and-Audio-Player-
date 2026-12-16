package com.google.crypto.tink.shaded.protobuf;

/* JADX INFO: loaded from: classes4.dex */
@CheckReturnValue
final class FieldInfo implements Comparable<FieldInfo> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final java.lang.reflect.Field f40387a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final FieldType f40388b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Class f40389c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f40390d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final java.lang.reflect.Field f40391e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f40392f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final boolean f40393g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final boolean f40394h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final OneofInfo f40395i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final java.lang.reflect.Field f40396j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final Class f40397k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final Object f40398l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final Internal.EnumVerifier f40399m;

    /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.FieldInfo$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f40400a = null;

        static {
            int[] r3 = new int[FieldType.values().length];
            f40400a = r3;
            r3[FieldType.f40424o.ordinal()] = 1;     // Catch: NoSuchFieldError -> L8
        L12:
            f40400a[FieldType.f40432w.ordinal()] = 2;     // Catch: NoSuchFieldError -> L9
        L14:
            f40400a[FieldType.G.ordinal()] = 3;     // Catch: NoSuchFieldError -> L10
        L18:
            f40400a[FieldType.f40410c0.ordinal()] = 4;     // Catch: NoSuchFieldError -> L11
            return;
        }
    }

    public static final class Builder {
    }

    public int a(FieldInfo r3) {
        return this.f40390d - r3.f40390d;
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(FieldInfo r3) {
        return a(r3);
    }

    public java.lang.reflect.Field d() {
        return this.f40396j;
    }

    public Internal.EnumVerifier e() {
        return this.f40399m;
    }

    public java.lang.reflect.Field f() {
        return this.f40387a;
    }

    public int h() {
        return this.f40390d;
    }

    public Object i() {
        return this.f40398l;
    }

    public Class k() {
        int r3 = AnonymousClass1.f40400a[this.f40388b.ordinal()];
        if (r3 != 1) goto L5;
    L14:
        java.lang.reflect.Field r4 = this.f40387a;
        if (r4 == null) goto L19;
        return r4.getType();
    L19:
        return this.f40397k;
    L5:
        if (r3 == 2) goto L14;
        if (r3 == 3) goto L13;
        if (r3 == 4) goto L13;
        return null;
    L13:
        return this.f40389c;
    }

    public OneofInfo l() {
        return this.f40395i;
    }

    public java.lang.reflect.Field o() {
        return this.f40391e;
    }

    public int p() {
        return this.f40392f;
    }

    public FieldType s() {
        return this.f40388b;
    }

    public boolean t() {
        return this.f40394h;
    }

    public boolean u() {
        return this.f40393g;
    }
}
