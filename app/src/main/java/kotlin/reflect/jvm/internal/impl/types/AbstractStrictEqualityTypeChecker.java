package kotlin.reflect.jvm.internal.impl.types;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.types.model.FlexibleTypeMarker;
import kotlin.reflect.jvm.internal.impl.types.model.KotlinTypeMarker;
import kotlin.reflect.jvm.internal.impl.types.model.SimpleTypeMarker;
import kotlin.reflect.jvm.internal.impl.types.model.TypeArgumentMarker;
import kotlin.reflect.jvm.internal.impl.types.model.TypeSystemContext;

/* JADX INFO: loaded from: classes7.dex */
public final class AbstractStrictEqualityTypeChecker {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final AbstractStrictEqualityTypeChecker f90200a = null;

    static {
        f90200a = new AbstractStrictEqualityTypeChecker();
    }

    private AbstractStrictEqualityTypeChecker() {
    }

    private final boolean a(TypeSystemContext r9, SimpleTypeMarker r10, SimpleTypeMarker r11) {
        if (r9.i(r10) == r9.i(r11)) goto L5;
    L36:
        return false;
    L5:
        if (r9.p(r10) != r9.p(r11)) goto L36;
        if (r9.C0(r10) != null) goto L9;
        boolean r3 = true;
    L11:
        if (r9.C0(r11) != null) goto L13;
        boolean r4 = true;
    L14:
        if (r3 != r4) goto L36;
        if (r9.F0(r9.e(r10), r9.e(r11)) == false) goto L36;
        if (r9.u(r10, r11) == false) goto L21;
        return true;
    L21:
        int r5 = r9.i(r10);
        int r6 = 0;
    L22:
        if (r6 >= r5) goto L35;
        TypeArgumentMarker r7 = r9.f0(r10, r6);
        TypeArgumentMarker r8 = r9.f0(r11, r6);
        if (r9.n(r7) != r9.n(r8)) goto L25;
        if (r9.n(r7) == true) goto L34;
        if (r9.O(r7) != r9.O(r8)) goto L30;
        if (c(r9, r9.Q(r7), r9.Q(r8)) == true) goto L34;
        return false;
    L30:
        return false;
    L34:
        r6 = r6 + 1;
        goto L22
    L25:
        return false;
    L35:
        return true;
    L13:
        r4 = false;
        goto L14
    L9:
        r3 = false;
        goto L11
    }

    private final boolean c(TypeSystemContext r5, KotlinTypeMarker r6, KotlinTypeMarker r7) {
        if (r6 != r7) goto L5;
        return true;
    L5:
        SimpleTypeMarker r3 = r5.a(r6);
        SimpleTypeMarker r4 = r5.a(r7);
        if (r3 == null) goto L10;
        if (r4 == null) goto L10;
        return a(r5, r3, r4);
    L10:
        FlexibleTypeMarker r8 = r5.G(r6);
        FlexibleTypeMarker r9 = r5.G(r7);
        if (r8 == null) goto L18;
        if (r9 == null) goto L18;
        if (a(r5, r5.d(r8), r5.d(r9)) == false) goto L18;
        if (a(r5, r5.g(r8), r5.g(r9)) == false) goto L18;
        return true;
    L18:
        return false;
    }

    public final boolean b(TypeSystemContext r3, KotlinTypeMarker r4, KotlinTypeMarker r5) {
        Intrinsics.h(r3, "context");
        Intrinsics.h(r4, "a");
        Intrinsics.h(r5, DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B);
        return c(r3, r4, r5);
    }
}
