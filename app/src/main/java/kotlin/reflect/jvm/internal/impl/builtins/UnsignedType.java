package kotlin.reflect.jvm.internal.impl.builtins;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.Name;

/* JADX INFO: loaded from: classes7.dex */
public final enum UnsignedType extends Enum<UnsignedType> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final UnsignedType f87216d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final UnsignedType f87217e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final UnsignedType f87218f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final UnsignedType f87219g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final /* synthetic */ UnsignedType[] f87220h = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ClassId f87221a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Name f87222b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ClassId f87223c;

    static {
        ClassId r3 = ClassId.e("kotlin/UByte");
        Intrinsics.g(r3, "fromString(\"kotlin/UByte\")");
        f87216d = new UnsignedType("UBYTE", 0, r3);
        ClassId r4 = ClassId.e("kotlin/UShort");
        Intrinsics.g(r4, "fromString(\"kotlin/UShort\")");
        f87217e = new UnsignedType("USHORT", 1, r4);
        ClassId r5 = ClassId.e("kotlin/UInt");
        Intrinsics.g(r5, "fromString(\"kotlin/UInt\")");
        f87218f = new UnsignedType("UINT", 2, r5);
        ClassId r6 = ClassId.e("kotlin/ULong");
        Intrinsics.g(r6, "fromString(\"kotlin/ULong\")");
        f87219g = new UnsignedType("ULONG", 3, r6);
        f87220h = d();
    }

    private UnsignedType(String r3, int r4, ClassId r5) {
        super(r3, r4);
        this.f87221a = r5;
        Name r6 = r5.j();
        Intrinsics.g(r6, "classId.shortClassName");
        this.f87222b = r6;
        this.f87223c = new ClassId(r5.h(), Name.i(r6.d() + "Array"));
    }

    private static final /* synthetic */ UnsignedType[] d() {
        return new UnsignedType[]{f87216d, f87217e, f87218f, f87219g};
    }

    public static UnsignedType valueOf(String r3) {
        return (UnsignedType) Enum.valueOf(UnsignedType.class, r3);
    }

    public static UnsignedType[] values() {
        return (UnsignedType[]) f87220h.clone();
    }

    public final ClassId h() {
        return this.f87223c;
    }

    public final ClassId i() {
        return this.f87221a;
    }

    public final Name k() {
        return this.f87222b;
    }
}
