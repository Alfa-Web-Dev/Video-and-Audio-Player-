package kotlin.reflect.jvm.internal.impl.load.java;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.util.capitalizeDecapitalize.CapitalizeDecapitalizeKt;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes7.dex */
public final class JvmAbi {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final JvmAbi f87937a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final FqName f87938b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final ClassId f87939c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final ClassId f87940d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final ClassId f87941e = null;

    static {
        f87937a = new JvmAbi();
        FqName r3 = new FqName("kotlin.jvm.JvmField");
        f87938b = r3;
        ClassId r4 = ClassId.m(r3);
        Intrinsics.g(r4, "topLevel(JVM_FIELD_ANNOTATION_FQ_NAME)");
        f87939c = r4;
        ClassId r5 = ClassId.m(new FqName("kotlin.reflect.jvm.internal.ReflectionFactoryImpl"));
        Intrinsics.g(r5, "topLevel(FqName(\"kotlin.….ReflectionFactoryImpl\"))");
        f87940d = r5;
        ClassId r6 = ClassId.e("kotlin/jvm/internal/RepeatableContainer");
        Intrinsics.g(r6, "fromString(\"kotlin/jvm/i…nal/RepeatableContainer\")");
        f87941e = r6;
    }

    private JvmAbi() {
    }

    public static final String b(String r3) {
        Intrinsics.h(r3, "propertyName");
        if (f(r3) == false) goto L6;
        return r3;
    L6:
        return "get" + CapitalizeDecapitalizeKt.a(r3);
    }

    public static final boolean c(String r4) {
        Intrinsics.h(r4, "name");
        if (StringsKt.a0(r4, "get", false, 2, null) == false) goto L5;
        return true;
    L5:
        if (StringsKt.a0(r4, "is", false, 2, null) == true) goto L10;
        return false;
    L10:
        return true;
    }

    public static final boolean d(String r4) {
        Intrinsics.h(r4, "name");
        return StringsKt.a0(r4, "set", false, 2, null);
    }

    public static final String e(String r3) {
        Intrinsics.h(r3, "propertyName");
        StringBuilder r4 = new StringBuilder();
        r4.append("set");
        if (f(r3) == false) goto L5;
        String r5 = r3.substring(2);
        Intrinsics.g(r5, "this as java.lang.String).substring(startIndex)");
    L6:
        r4.append(r5);
        return r4.toString();
    L5:
        r5 = CapitalizeDecapitalizeKt.a(r3);
        goto L6
    }

    public static final boolean f(String r4) {
        Intrinsics.h(r4, "name");
        if (StringsKt.a0(r4, "is", false, 2, null) == true) goto L6;
        return false;
    L6:
        if (r4.length() != 2) goto L8;
        return false;
    L8:
        char r5 = r4.charAt(2);
        if (Intrinsics.j(97, r5) <= 0) goto L11;
        return true;
    L11:
        if (Intrinsics.j(r5, 122) > 0) goto L16;
        return false;
    L16:
        return true;
    }

    public final ClassId a() {
        return f87941e;
    }
}
