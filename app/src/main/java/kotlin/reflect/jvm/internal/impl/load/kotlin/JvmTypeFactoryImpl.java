package kotlin.reflect.jvm.internal.impl.load.kotlin;

import androidx.exifinterface.media.ExifInterface;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.builtins.PrimitiveType;
import kotlin.reflect.jvm.internal.impl.resolve.jvm.JvmClassName;
import kotlin.reflect.jvm.internal.impl.resolve.jvm.JvmPrimitiveType;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
final class JvmTypeFactoryImpl implements JvmTypeFactory<JvmType> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final JvmTypeFactoryImpl f88487a = null;

    public /* synthetic */ class WhenMappings {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f88488a = null;

        static {
            int[] r3 = new int[PrimitiveType.values().length];
            r3[PrimitiveType.f87101g.ordinal()] = 1;     // Catch: NoSuchFieldError -> L13
        L23:
            r3[PrimitiveType.f87102h.ordinal()] = 2;     // Catch: NoSuchFieldError -> L14
        L35:
            r3[PrimitiveType.f87103i.ordinal()] = 3;     // Catch: NoSuchFieldError -> L15
        L25:
            r3[PrimitiveType.f87104j.ordinal()] = 4;     // Catch: NoSuchFieldError -> L16
        L27:
            r3[PrimitiveType.f87105k.ordinal()] = 5;     // Catch: NoSuchFieldError -> L17
        L21:
            r3[PrimitiveType.f87106l.ordinal()] = 6;     // Catch: NoSuchFieldError -> L18
        L29:
            r3[PrimitiveType.f87107m.ordinal()] = 7;     // Catch: NoSuchFieldError -> L19
        L31:
            r3[PrimitiveType.f87108n.ordinal()] = 8;     // Catch: NoSuchFieldError -> L20
        L11:
            f88488a = r3;
        }
    }

    static {
        f88487a = new JvmTypeFactoryImpl();
    }

    private JvmTypeFactoryImpl() {
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.JvmTypeFactory
    public /* bridge */ /* synthetic */ Object a(String r3) {
        return h(r3);
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.JvmTypeFactory
    public /* bridge */ /* synthetic */ Object b() {
        return k();
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.JvmTypeFactory
    public /* bridge */ /* synthetic */ Object c(Object r3) {
        return g((JvmType) r3);
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.JvmTypeFactory
    public /* bridge */ /* synthetic */ Object d(PrimitiveType r3) {
        return j(r3);
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.JvmTypeFactory
    public /* bridge */ /* synthetic */ String e(Object r3) {
        return l((JvmType) r3);
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.JvmTypeFactory
    public /* bridge */ /* synthetic */ Object f(String r3) {
        return i(r3);
    }

    public JvmType g(JvmType r3) {
        Intrinsics.h(r3, "possiblyPrimitiveType");
        if ((r3 instanceof JvmType.Primitive) == false) goto L8;
        JvmType.Primitive r4 = (JvmType.Primitive) r3;
        if (r4.i() == null) goto L9;
        String r5 = JvmClassName.c(r4.i().o()).f();
        Intrinsics.g(r5, "byFqNameWithoutInnerClas…apperFqName).internalName");
        return i(r5);
    L9:
        return r3;
    L8:
        return r3;
    }

    public JvmType h(String r9) {
        Intrinsics.h(r9, "representation");
        r9.length();
        char r3 = r9.charAt(0);
        JvmPrimitiveType[] r4 = JvmPrimitiveType.values();
        int r5 = r4.length;
        int r6 = 0;
    L4:
        if (r6 >= r5) goto L9;
        JvmPrimitiveType r7 = r4[r6];
        if (r7.h().charAt(0) == r3) goto L10;
        r6 = r6 + 1;
    L10:
        if (r7 == null) goto L14;
        return new JvmType.Primitive(r7);
    L14:
        if (r3 != 'V') goto L18;
        return new JvmType.Primitive(null);
    L18:
        if (r3 != '[') goto L22;
        String r10 = r9.substring(1);
        Intrinsics.g(r10, "this as java.lang.String).substring(startIndex)");
        return new JvmType.Array(h(r10));
    L22:
        if (r3 != 'L') goto L24;
        StringsKt.j0(r9, ';', false, 2, null);
    L24:
        String r11 = r9.substring(1, r9.length() - 1);
        Intrinsics.g(r11, "this as java.lang.String…ing(startIndex, endIndex)");
        return new JvmType.Object(r11);
    L9:
        r7 = null;
        goto L10
    }

    public JvmType.Object i(String r3) {
        Intrinsics.h(r3, "internalName");
        return new JvmType.Object(r3);
    }

    public JvmType j(PrimitiveType r3) {
        Intrinsics.h(r3, "primitiveType");
        switch(WhenMappings.f88488a[r3.ordinal()]) {
            case 1: goto L21;
            case 2: goto L19;
            case 3: goto L17;
            case 4: goto L15;
            case 5: goto L13;
            case 6: goto L11;
            case 7: goto L9;
            case 8: goto L7;
            default: goto L5;
        };
    L5:
        throw new NoWhenBranchMatchedException();
    L7:
        return JvmType.f88475a.d();
    L9:
        return JvmType.f88475a.g();
    L11:
        return JvmType.f88475a.e();
    L13:
        return JvmType.f88475a.f();
    L15:
        return JvmType.f88475a.h();
    L17:
        return JvmType.f88475a.b();
    L19:
        return JvmType.f88475a.c();
    L21:
        return JvmType.f88475a.a();
    }

    public JvmType k() {
        return i("java/lang/Class");
    }

    public String l(JvmType r3) {
        Intrinsics.h(r3, "type");
        if ((r3 instanceof JvmType.Array) == false) goto L7;
        return '[' + l(((JvmType.Array) r3).i());
    L7:
        if ((r3 instanceof JvmType.Primitive) == false) goto L17;
        JvmPrimitiveType r4 = ((JvmType.Primitive) r3).i();
        if (r4 == null) goto L14;
        String r5 = r4.h();
        if (r5 == null) goto L22;
        return r5;
    L22:
        return ExifInterface.GPS_MEASUREMENT_INTERRUPTED;
    L14:
        return ExifInterface.GPS_MEASUREMENT_INTERRUPTED;
    L17:
        if ((r3 instanceof JvmType.Object) == false) goto L21;
        return 'L' + ((JvmType.Object) r3).i() + ';';
    L21:
        throw new NoWhenBranchMatchedException();
    }
}
