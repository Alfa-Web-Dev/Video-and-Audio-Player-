package kotlin.reflect.jvm.internal.impl.builtins;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.Name;

/* JADX INFO: loaded from: classes7.dex */
public final enum UnsignedArrayType extends Enum<UnsignedArrayType> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final UnsignedArrayType f87209c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final UnsignedArrayType f87210d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final UnsignedArrayType f87211e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final UnsignedArrayType f87212f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final /* synthetic */ UnsignedArrayType[] f87213g = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ClassId f87214a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Name f87215b;

    static {
        ClassId r3 = ClassId.e("kotlin/UByteArray");
        Intrinsics.g(r3, "fromString(\"kotlin/UByteArray\")");
        f87209c = new UnsignedArrayType("UBYTEARRAY", 0, r3);
        ClassId r4 = ClassId.e("kotlin/UShortArray");
        Intrinsics.g(r4, "fromString(\"kotlin/UShortArray\")");
        f87210d = new UnsignedArrayType("USHORTARRAY", 1, r4);
        ClassId r5 = ClassId.e("kotlin/UIntArray");
        Intrinsics.g(r5, "fromString(\"kotlin/UIntArray\")");
        f87211e = new UnsignedArrayType("UINTARRAY", 2, r5);
        ClassId r6 = ClassId.e("kotlin/ULongArray");
        Intrinsics.g(r6, "fromString(\"kotlin/ULongArray\")");
        f87212f = new UnsignedArrayType("ULONGARRAY", 3, r6);
        f87213g = d();
    }

    private UnsignedArrayType(String r3, int r4, ClassId r5) {
        super(r3, r4);
        this.f87214a = r5;
        Name r6 = r5.j();
        Intrinsics.g(r6, "classId.shortClassName");
        this.f87215b = r6;
    }

    private static final /* synthetic */ UnsignedArrayType[] d() {
        return new UnsignedArrayType[]{f87209c, f87210d, f87211e, f87212f};
    }

    public static UnsignedArrayType valueOf(String r3) {
        return (UnsignedArrayType) Enum.valueOf(UnsignedArrayType.class, r3);
    }

    public static UnsignedArrayType[] values() {
        return (UnsignedArrayType[]) f87213g.clone();
    }

    public final Name h() {
        return this.f87215b;
    }
}
