package kotlin.jvm.internal;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.JvmName;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0010\u001e\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\u0007\u001a#\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00022\n\u0010\u0001\u001a\u0006\u0012\u0002\b\u00030\u0000H\u0007¢\u0006\u0004\b\u0004\u0010\u0005\u001a5\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00022\n\u0010\u0001\u001a\u0006\u0012\u0002\b\u00030\u00002\u0010\u0010\u0004\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u0002H\u0007¢\u0006\u0004\b\u0006\u0010\u0007\"\u001c\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\b¨\u0006\n"}, d2 = {"", "collection", "", "", "a", "(Ljava/util/Collection;)[Ljava/lang/Object;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/util/Collection;[Ljava/lang/Object;)[Ljava/lang/Object;", "[Ljava/lang/Object;", "EMPTY", "kotlin-stdlib"}, k = 2, mv = {2, 2, 0}, xi = 48)
@JvmName
@SourceDebugExtension
public final class CollectionToArray {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Object[] f86614a = null;

    static {
        f86614a = new Object[0];
    }

    public static final Object[] a(Collection r4) {
        Intrinsics.h(r4, "collection");
        int r3 = r4.size();
        if (r3 == 0) goto L5;
        Iterator r5 = r4.iterator();
        if (r5.hasNext() == false) goto L9;
        Object[] r6 = new Object[r3];
        int r7 = 0;
    L11:
        int r8 = r7 + 1;
        r6[r7] = r5.next();
        if (r8 < r6.length) goto L26;
        if (r5.hasNext() == false) goto L15;
        int r9 = ((r8 * 3) + 1) >>> 1;
        if (r9 > r8) goto L23;
        r9 = 2147483645;
        if (r8 < 2147483645) goto L23;
        throw new OutOfMemoryError();
    L23:
        r6 = Arrays.copyOf(r6, r9);
        Intrinsics.g(r6, "copyOf(...)");
    L24:
        r7 = r8;
        goto L11
    L15:
        return r6;
    L26:
        if (r5.hasNext() == true) goto L24;
        Object[] r10 = Arrays.copyOf(r6, r8);
        Intrinsics.g(r10, "copyOf(...)");
        return r10;
    L9:
        return f86614a;
    L5:
        return f86614a;
    }

    public static final Object[] b(Collection r5, Object[] r6) {
        Intrinsics.h(r5, "collection");
        r6.getClass();
        int r3 = r5.size();
        int r4 = 0;
        if (r3 == 0) goto L5;
        Iterator r7 = r5.iterator();
        if (r7.hasNext() == true) goto L15;
        if (r6.length <= 0) goto L13;
        r6[0] = null;
    L13:
        return r6;
    L15:
        if (r3 > r6.length) goto L17;
        Object[] r8 = r6;
    L18:
        int r9 = r4 + 1;
        r8[r4] = r7.next();
        if (r9 < r8.length) goto L33;
        if (r7.hasNext() == false) goto L22;
        int r10 = ((r9 * 3) + 1) >>> 1;
        if (r10 > r9) goto L30;
        r10 = 2147483645;
        if (r9 < 2147483645) goto L30;
        throw new OutOfMemoryError();
    L30:
        r8 = Arrays.copyOf(r8, r10);
        Intrinsics.g(r8, "copyOf(...)");
    L31:
        r4 = r9;
        goto L18
    L22:
        return r8;
    L33:
        if (r7.hasNext() == true) goto L31;
        if (r8 != r6) goto L37;
        r6[r9] = null;
        return r6;
    L37:
        Object[] r11 = Arrays.copyOf(r8, r9);
        Intrinsics.g(r11, "copyOf(...)");
        return r11;
    L17:
        Object r12 = Array.newInstance(r6.getClass().getComponentType(), r3);
        Intrinsics.f(r12, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        r8 = (Object[]) r12;
        goto L18
    L5:
        if (r6.length <= 0) goto L13;
        r6[0] = null;
        return r6;
    }
}
