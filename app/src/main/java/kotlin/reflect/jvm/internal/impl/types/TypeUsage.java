package kotlin.reflect.jvm.internal.impl.types;

import com.google.android.gms.stats.CodePackage;

/* JADX INFO: loaded from: classes7.dex */
public final enum TypeUsage extends Enum<TypeUsage> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final TypeUsage f90362a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final TypeUsage f90363b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final /* synthetic */ TypeUsage[] f90364c = null;

    static {
        f90362a = new TypeUsage("SUPERTYPE", 0);
        f90363b = new TypeUsage(CodePackage.COMMON, 1);
        f90364c = d();
    }

    private TypeUsage(String r3, int r4) {
        super(r3, r4);
    }

    private static final /* synthetic */ TypeUsage[] d() {
        return new TypeUsage[]{f90362a, f90363b};
    }

    public static TypeUsage valueOf(String r3) {
        return (TypeUsage) Enum.valueOf(TypeUsage.class, r3);
    }

    public static TypeUsage[] values() {
        return (TypeUsage[]) f90364c.clone();
    }
}
