package kotlin.reflect.jvm.internal.impl.builtins;

import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.name.Name;

/* JADX INFO: loaded from: classes7.dex */
public final enum PrimitiveType extends Enum<PrimitiveType> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Companion f87099e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Set f87100f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final PrimitiveType f87101g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final PrimitiveType f87102h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final PrimitiveType f87103i = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final PrimitiveType f87104j = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final PrimitiveType f87105k = null;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final PrimitiveType f87106l = null;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final PrimitiveType f87107m = null;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final PrimitiveType f87108n = null;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final /* synthetic */ PrimitiveType[] f87109o = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Name f87110a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Name f87111b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Lazy f87112c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Lazy f87113d;

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker r3) {
            this();
        }

        private Companion() {
        }
    }

    static {
        f87101g = new PrimitiveType("BOOLEAN", 0, "Boolean");
        PrimitiveType r4 = new PrimitiveType("CHAR", 1, "Char");
        f87102h = r4;
        PrimitiveType r5 = new PrimitiveType("BYTE", 2, "Byte");
        f87103i = r5;
        PrimitiveType r6 = new PrimitiveType("SHORT", 3, "Short");
        f87104j = r6;
        PrimitiveType r7 = new PrimitiveType("INT", 4, "Int");
        f87105k = r7;
        PrimitiveType r8 = new PrimitiveType("FLOAT", 5, "Float");
        f87106l = r8;
        PrimitiveType r9 = new PrimitiveType("LONG", 6, "Long");
        f87107m = r9;
        PrimitiveType r10 = new PrimitiveType("DOUBLE", 7, "Double");
        f87108n = r10;
        f87109o = d();
        f87099e = new Companion(null);
        f87100f = SetsKt.j(new PrimitiveType[]{r4, r5, r6, r7, r8, r9, r10});
    }

    private PrimitiveType(String r3, int r4, String r5) {
        super(r3, r4);
        Name r6 = Name.i(r5);
        Intrinsics.g(r6, "identifier(typeName)");
        this.f87110a = r6;
        Name r7 = Name.i(r5 + "Array");
        Intrinsics.g(r7, "identifier(\"${typeName}Array\")");
        this.f87111b = r7;
        LazyThreadSafetyMode r8 = LazyThreadSafetyMode.f86118b;
        this.f87112c = LazyKt.a(r8, new PrimitiveType$typeFqName$2(this));
        this.f87113d = LazyKt.a(r8, new PrimitiveType$arrayTypeFqName$2(this));
    }

    private static final /* synthetic */ PrimitiveType[] d() {
        return new PrimitiveType[]{f87101g, f87102h, f87103i, f87104j, f87105k, f87106l, f87107m, f87108n};
    }

    public static PrimitiveType valueOf(String r3) {
        return (PrimitiveType) Enum.valueOf(PrimitiveType.class, r3);
    }

    public static PrimitiveType[] values() {
        return (PrimitiveType[]) f87109o.clone();
    }

    public final FqName h() {
        return (FqName) this.f87113d.getValue();
    }

    public final Name i() {
        return this.f87111b;
    }

    public final FqName k() {
        return (FqName) this.f87112c.getValue();
    }

    public final Name o() {
        return this.f87110a;
    }
}
