package org.checkerframework.framework.qual;

import com.google.android.gms.cast.MediaError;
import com.rareprob.adsengine.ListAdTypeShortCode;

/* JADX INFO: loaded from: classes7.dex */
public final enum TypeKind extends Enum<TypeKind> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final TypeKind f97527a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final TypeKind f97528b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final TypeKind f97529c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final TypeKind f97530d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final TypeKind f97531e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final TypeKind f97532f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final TypeKind f97533g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final TypeKind f97534h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final TypeKind f97535i = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final TypeKind f97536j = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final TypeKind f97537k = null;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final TypeKind f97538l = null;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final TypeKind f97539m = null;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final TypeKind f97540n = null;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final TypeKind f97541o = null;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final TypeKind f97542p = null;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final TypeKind f97543q = null;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final TypeKind f97544r = null;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final TypeKind f97545s = null;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final TypeKind f97546t = null;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final TypeKind f97547u = null;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final /* synthetic */ TypeKind[] f97548v = null;

    static {
        f97527a = new TypeKind("BOOLEAN", 0);
        f97528b = new TypeKind("BYTE", 1);
        f97529c = new TypeKind("SHORT", 2);
        f97530d = new TypeKind("INT", 3);
        f97531e = new TypeKind("LONG", 4);
        f97532f = new TypeKind("CHAR", 5);
        f97533g = new TypeKind("FLOAT", 6);
        f97534h = new TypeKind("DOUBLE", 7);
        f97535i = new TypeKind("VOID", 8);
        f97536j = new TypeKind(ListAdTypeShortCode.NONE, 9);
        f97537k = new TypeKind("NULL", 10);
        f97538l = new TypeKind("ARRAY", 11);
        f97539m = new TypeKind("DECLARED", 12);
        f97540n = new TypeKind(MediaError.ERROR_TYPE_ERROR, 13);
        f97541o = new TypeKind("TYPEVAR", 14);
        f97542p = new TypeKind("WILDCARD", 15);
        f97543q = new TypeKind("PACKAGE", 16);
        f97544r = new TypeKind("EXECUTABLE", 17);
        f97545s = new TypeKind("OTHER", 18);
        f97546t = new TypeKind("UNION", 19);
        f97547u = new TypeKind("INTERSECTION", 20);
        f97548v = d();
    }

    private TypeKind(String r3, int r4) {
        super(r3, r4);
    }

    private static /* synthetic */ TypeKind[] d() {
        return new TypeKind[]{f97527a, f97528b, f97529c, f97530d, f97531e, f97532f, f97533g, f97534h, f97535i, f97536j, f97537k, f97538l, f97539m, f97540n, f97541o, f97542p, f97543q, f97544r, f97545s, f97546t, f97547u};
    }

    public static TypeKind valueOf(String r3) {
        return (TypeKind) Enum.valueOf(TypeKind.class, r3);
    }

    public static TypeKind[] values() {
        return (TypeKind[]) f97548v.clone();
    }
}
