package kotlin.reflect.jvm.internal.impl.name;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class FqNamesUtilKt {

    public /* synthetic */ class WhenMappings {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f89304a = null;

        static {
            int[] r3 = new int[State.values().length];
            r3[State.f89381a.ordinal()] = 1;     // Catch: NoSuchFieldError -> L8
        L11:
            r3[State.f89383c.ordinal()] = 2;     // Catch: NoSuchFieldError -> L9
        L15:
            r3[State.f89382b.ordinal()] = 3;     // Catch: NoSuchFieldError -> L10
        L6:
            f89304a = r3;
        }
    }

    public static final Object a(FqName r5, Map r6) {
        Intrinsics.h(r5, "<this>");
        Intrinsics.h(r6, "values");
        LinkedHashMap r3 = new LinkedHashMap();
        Iterator r7 = r6.entrySet().iterator();
    L4:
        if (r7.hasNext() == false) goto L11;
        Map.Entry r4 = (Map.Entry) r7.next();
        FqName r8 = (FqName) r4.getKey();
        if (Intrinsics.c(r5, r8) == true) goto L9;
        if (b(r5, r8) == false) goto L4;
    L9:
        r3.put(r4.getKey(), r4.getValue());
        goto L4
    L11:
        if (r3.isEmpty() == false) goto L14;
        r3 = null;
    L14:
        if (r3 != null) goto L16;
        return null;
    L16:
        Iterator r9 = r3.entrySet().iterator();
        if (r9.hasNext() == true) goto L19;
        Object r10 = null;
    L28:
        Map.Entry r11 = (Map.Entry) r10;
        if (r11 != null) goto L31;
        return null;
    L31:
        return r11.getValue();
    L19:
        r10 = r9.next();
        if (r9.hasNext() == false) goto L28;
        int r12 = g((FqName) ((Map.Entry) r10).getKey(), r5).b().length();
    L23:
        Object r13 = r9.next();
        int r14 = g((FqName) ((Map.Entry) r13).getKey(), r5).b().length();
        if (r12 <= r14) goto L27;
        r10 = r13;
        r12 = r14;
    L27:
        if (r9.hasNext() == true) goto L23;
        goto L28
    }

    public static final boolean b(FqName r3, FqName r4) {
        Intrinsics.h(r3, "<this>");
        Intrinsics.h(r4, "packageName");
        return Intrinsics.c(f(r3), r4);
    }

    private static final boolean c(String r3, String r4) {
        if (StringsKt.a0(r3, r4, false, 2, null) == true) goto L5;
    L8:
        return false;
    L5:
        if (r3.charAt(r4.length()) != '.') goto L8;
        return true;
    }

    public static final boolean d(FqName r3, FqName r4) {
        Intrinsics.h(r3, "<this>");
        Intrinsics.h(r4, "packageName");
        if (Intrinsics.c(r3, r4) == false) goto L6;
        return true;
    L6:
        if (r4.d() == false) goto L8;
        return true;
    L8:
        String r5 = r3.b();
        Intrinsics.g(r5, "this.asString()");
        String r6 = r4.b();
        Intrinsics.g(r6, "packageName.asString()");
        return c(r5, r6);
    }

    public static final boolean e(String r7) {
        if (r7 != null) goto L5;
        return false;
    L5:
        State r3 = State.f89381a;
        int r4 = 0;
    L7:
        if (r4 >= r7.length()) goto L27;
        char r5 = r7.charAt(r4);
        int r6 = WhenMappings.f89304a[r3.ordinal()];
        if (r6 == 1) goto L22;
        if (r6 == 2) goto L22;
        if (r6 != 3) goto L25;
        if (r5 != '.') goto L19;
        r3 = State.f89383c;
        goto L25
    L19:
        if (Character.isJavaIdentifierPart(r5) == true) goto L25;
        return false;
    L25:
        r4 = r4 + 1;
    L22:
        if (Character.isJavaIdentifierStart(r5) == false) goto L23;
        r3 = State.f89382b;
        goto L25
    L23:
        return false;
    L27:
        if (r3 == State.f89383c) goto L29;
        return true;
    L29:
        return false;
    }

    public static final FqName f(FqName r3) {
        Intrinsics.h(r3, "<this>");
        if (r3.d() == false) goto L7;
        return null;
    L7:
        return r3.e();
    }

    public static final FqName g(FqName r3, FqName r4) {
        Intrinsics.h(r3, "<this>");
        Intrinsics.h(r4, "prefix");
        if (d(r3, r4) == true) goto L5;
    L13:
        return r3;
    L5:
        if (r4.d() == true) goto L13;
        if (Intrinsics.c(r3, r4) == false) goto L11;
        FqName r5 = FqName.f89294c;
        Intrinsics.g(r5, "ROOT");
        return r5;
    L11:
        String r6 = r3.b();
        Intrinsics.g(r6, "asString()");
        String r7 = r6.substring(r4.b().length() + 1);
        Intrinsics.g(r7, "this as java.lang.String).substring(startIndex)");
        return new FqName(r7);
    }
}
