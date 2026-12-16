package org.checkerframework.framework.qual;

/* JADX INFO: loaded from: classes7.dex */
public final enum TypeUseLocation extends Enum<TypeUseLocation> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final TypeUseLocation f97549a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final TypeUseLocation f97550b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final TypeUseLocation f97551c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final TypeUseLocation f97552d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final TypeUseLocation f97553e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final TypeUseLocation f97554f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final TypeUseLocation f97555g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final TypeUseLocation f97556h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final TypeUseLocation f97557i = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final TypeUseLocation f97558j = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final TypeUseLocation f97559k = null;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final TypeUseLocation f97560l = null;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final TypeUseLocation f97561m = null;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final TypeUseLocation f97562n = null;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final TypeUseLocation f97563o = null;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final TypeUseLocation f97564p = null;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final /* synthetic */ TypeUseLocation[] f97565q = null;

    static {
        f97549a = new TypeUseLocation("FIELD", 0);
        f97550b = new TypeUseLocation("LOCAL_VARIABLE", 1);
        f97551c = new TypeUseLocation("RESOURCE_VARIABLE", 2);
        f97552d = new TypeUseLocation("EXCEPTION_PARAMETER", 3);
        f97553e = new TypeUseLocation("RECEIVER", 4);
        f97554f = new TypeUseLocation("PARAMETER", 5);
        f97555g = new TypeUseLocation("RETURN", 6);
        f97556h = new TypeUseLocation("CONSTRUCTOR_RESULT", 7);
        f97557i = new TypeUseLocation("LOWER_BOUND", 8);
        f97558j = new TypeUseLocation("EXPLICIT_LOWER_BOUND", 9);
        f97559k = new TypeUseLocation("IMPLICIT_LOWER_BOUND", 10);
        f97560l = new TypeUseLocation("UPPER_BOUND", 11);
        f97561m = new TypeUseLocation("EXPLICIT_UPPER_BOUND", 12);
        f97562n = new TypeUseLocation("IMPLICIT_UPPER_BOUND", 13);
        f97563o = new TypeUseLocation("OTHERWISE", 14);
        f97564p = new TypeUseLocation("ALL", 15);
        f97565q = d();
    }

    private TypeUseLocation(String r3, int r4) {
        super(r3, r4);
    }

    private static /* synthetic */ TypeUseLocation[] d() {
        return new TypeUseLocation[]{f97549a, f97550b, f97551c, f97552d, f97553e, f97554f, f97555g, f97556h, f97557i, f97558j, f97559k, f97560l, f97561m, f97562n, f97563o, f97564p};
    }

    public static TypeUseLocation valueOf(String r3) {
        return (TypeUseLocation) Enum.valueOf(TypeUseLocation.class, r3);
    }

    public static TypeUseLocation[] values() {
        return (TypeUseLocation[]) f97565q.clone();
    }
}
