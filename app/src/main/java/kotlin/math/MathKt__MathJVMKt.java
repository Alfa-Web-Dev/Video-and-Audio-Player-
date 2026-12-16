package kotlin.math;

import com.google.android.gms.cast.MediaTrack;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0010\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\r\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0007¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0013\u0010\u0005\u001a\u00020\u0004*\u00020\u0000H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0013\u0010\b\u001a\u00020\u0001*\u00020\u0007H\u0007¢\u0006\u0004\b\b\u0010\t\u001a\u0013\u0010\n\u001a\u00020\u0004*\u00020\u0007H\u0007¢\u0006\u0004\b\n\u0010\u000b\"\u001e\u0010\u0010\u001a\u00020\u0001*\u00020\u00018FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u000e\u0010\u000f\u001a\u0004\b\f\u0010\r\"\u001e\u0010\u0010\u001a\u00020\u0001*\u00020\u00048FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u000e\u0010\u0013\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0014"}, d2 = {"", "", "c", "(D)I", "", "e", "(D)J", "", "d", "(F)I", "f", "(F)J", "a", "(I)I", "getSign$annotations", "(I)V", MediaTrack.ROLE_SIGN, DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(J)I", "(J)V", "kotlin-stdlib"}, k = 5, mv = {2, 2, 0}, xi = 49, xs = "kotlin/math/MathKt")
class MathKt__MathJVMKt extends MathKt__MathHKt {
    public static int a(int r3) {
        return Integer.signum(r3);
    }

    public static int b(long r3) {
        return Long.signum(r3);
    }

    public static int c(double r3) {
        if (Double.isNaN(r3) == true) goto L15;
        if (r3 <= 2.147483647E9d) goto L9;
        return Integer.MAX_VALUE;
    L9:
        if (r3 >= (-2.147483648E9d)) goto L13;
        return Integer.MIN_VALUE;
    L13:
        return (int) Math.round(r3);
    L15:
        throw new IllegalArgumentException("Cannot round NaN value.");
    }

    public static int d(float r3) {
        if (Float.isNaN(r3) == true) goto L7;
        return Math.round(r3);
    L7:
        throw new IllegalArgumentException("Cannot round NaN value.");
    }

    public static long e(double r3) {
        if (Double.isNaN(r3) == true) goto L7;
        return Math.round(r3);
    L7:
        throw new IllegalArgumentException("Cannot round NaN value.");
    }

    public static long f(float r3) {
        return e(r3);
    }
}
