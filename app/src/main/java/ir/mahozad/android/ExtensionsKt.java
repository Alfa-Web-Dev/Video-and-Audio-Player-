package ir.mahozad.android;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.ranges.ClosedFloatingPointRange;
import kotlin.ranges.RangesKt;
import org.jacoco.agent.rt.internal_8ff85ea.Offline;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0013\u0010\u0001\u001a\u00020\u0000*\u00020\u0000H\u0000¢\u0006\u0004\b\u0001\u0010\u0002\u001a\"\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00000\u0004*\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0000H\u0080\u0004¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(F)F", "that", "Lkotlin/ranges/ClosedFloatingPointRange;", "c", "(FF)Lkotlin/ranges/ClosedFloatingPointRange;", "piechart_release"}, k = 2, mv = {1, 5, 1}, xi = 48)
public final class ExtensionsKt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static transient /* synthetic */ boolean[] f85326a;

    private static /* synthetic */ boolean[] a() {
        boolean[] r3 = f85326a;
        if (r3 != null) goto L6;
        boolean[] r4 = Offline.a(2735283906743010814L, "ir/mahozad/android/ExtensionsKt", 40);
        f85326a = r4;
        return r4;
    L6:
        return r3;
    }

    public static final float b(float r3) {
        float r4 = ((r3 / 360) * 2) * 3.1415927f;
        a()[26] = true;
        return r4;
    }

    public static final ClosedFloatingPointRange c(float r3, float r4) {
        boolean[] r5 = a();
        ClosedFloatingPointRange r6 = RangesKt.b(r3, r4 - 1.0E-10f);
        r5[28] = true;
        return r6;
    }
}
