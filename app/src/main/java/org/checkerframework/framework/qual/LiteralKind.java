package org.checkerframework.framework.qual;

/* JADX INFO: loaded from: classes7.dex */
public final enum LiteralKind extends Enum<LiteralKind> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final LiteralKind f97516a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final LiteralKind f97517b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final LiteralKind f97518c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final LiteralKind f97519d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final LiteralKind f97520e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final LiteralKind f97521f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final LiteralKind f97522g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final LiteralKind f97523h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final LiteralKind f97524i = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final LiteralKind f97525j = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final /* synthetic */ LiteralKind[] f97526k = null;

    static {
        f97516a = new LiteralKind("NULL", 0);
        f97517b = new LiteralKind("INT", 1);
        f97518c = new LiteralKind("LONG", 2);
        f97519d = new LiteralKind("FLOAT", 3);
        f97520e = new LiteralKind("DOUBLE", 4);
        f97521f = new LiteralKind("BOOLEAN", 5);
        f97522g = new LiteralKind("CHAR", 6);
        f97523h = new LiteralKind("STRING", 7);
        f97524i = new LiteralKind("ALL", 8);
        f97525j = new LiteralKind("PRIMITIVE", 9);
        f97526k = d();
    }

    private LiteralKind(String r3, int r4) {
        super(r3, r4);
    }

    private static /* synthetic */ LiteralKind[] d() {
        return new LiteralKind[]{f97516a, f97517b, f97518c, f97519d, f97520e, f97521f, f97522g, f97523h, f97524i, f97525j};
    }

    public static LiteralKind valueOf(String r3) {
        return (LiteralKind) Enum.valueOf(LiteralKind.class, r3);
    }

    public static LiteralKind[] values() {
        return (LiteralKind[]) f97526k.clone();
    }
}
