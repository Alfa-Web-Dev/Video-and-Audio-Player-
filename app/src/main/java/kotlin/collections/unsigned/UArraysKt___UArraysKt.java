package kotlin.collections.unsigned;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.UByteArray;
import kotlin.UIntArray;
import kotlin.ULongArray;
import kotlin.UShortArray;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\t\u001a \u0010\u0003\u001a\u00020\u0002*\u0004\u0018\u00010\u00002\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\u0087\u0004¢\u0006\u0004\b\u0003\u0010\u0004\u001a \u0010\u0006\u001a\u00020\u0002*\u0004\u0018\u00010\u00052\b\u0010\u0001\u001a\u0004\u0018\u00010\u0005H\u0087\u0004¢\u0006\u0004\b\u0006\u0010\u0007\u001a \u0010\t\u001a\u00020\u0002*\u0004\u0018\u00010\b2\b\u0010\u0001\u001a\u0004\u0018\u00010\bH\u0087\u0004¢\u0006\u0004\b\t\u0010\n\u001a \u0010\f\u001a\u00020\u0002*\u0004\u0018\u00010\u000b2\b\u0010\u0001\u001a\u0004\u0018\u00010\u000bH\u0087\u0004¢\u0006\u0004\b\f\u0010\r\u001a\u0015\u0010\u000f\u001a\u00020\u000e*\u0004\u0018\u00010\u0000H\u0007¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u0015\u0010\u0011\u001a\u00020\u000e*\u0004\u0018\u00010\u0005H\u0007¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u0015\u0010\u0013\u001a\u00020\u000e*\u0004\u0018\u00010\bH\u0007¢\u0006\u0004\b\u0013\u0010\u0014\u001a\u0015\u0010\u0015\u001a\u00020\u000e*\u0004\u0018\u00010\u000bH\u0007¢\u0006\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Lkotlin/UIntArray;", "other", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "([I[I)Z", "Lkotlin/ULongArray;", "d", "([J[J)Z", "Lkotlin/UByteArray;", "c", "([B[B)Z", "Lkotlin/UShortArray;", "a", "([S[S)Z", "", "f", "([I)Ljava/lang/String;", CmcdData.STREAMING_FORMAT_HLS, "([J)Ljava/lang/String;", "e", "([B)Ljava/lang/String;", "g", "([S)Ljava/lang/String;", "kotlin-stdlib"}, k = 5, mv = {2, 2, 0}, xi = 49, xs = "kotlin/collections/unsigned/UArraysKt")
@SourceDebugExtension
class UArraysKt___UArraysKt extends UArraysKt___UArraysJvmKt {
    public static boolean a(short[] r3, short[] r4) {
        if (r3 != null) goto L5;
        r3 = null;
    L5:
        if (r4 != null) goto L8;
        r4 = null;
    L8:
        return Arrays.equals(r3, r4);
    }

    public static boolean b(int[] r3, int[] r4) {
        if (r3 != null) goto L5;
        r3 = null;
    L5:
        if (r4 != null) goto L8;
        r4 = null;
    L8:
        return Arrays.equals(r3, r4);
    }

    public static boolean c(byte[] r3, byte[] r4) {
        if (r3 != null) goto L5;
        r3 = null;
    L5:
        if (r4 != null) goto L8;
        r4 = null;
    L8:
        return Arrays.equals(r3, r4);
    }

    public static boolean d(long[] r3, long[] r4) {
        if (r3 != null) goto L5;
        r3 = null;
    L5:
        if (r4 != null) goto L8;
        r4 = null;
    L8:
        return Arrays.equals(r3, r4);
    }

    public static String e(byte[] r9) {
        if (r9 == null) goto L7;
        String r10 = CollectionsKt.B0(UByteArray.a(r9), ", ", "[", "]", 0, null, null, 56, null);
        if (r10 == null) goto L9;
        return r10;
    L9:
        return "null";
    L7:
        return "null";
    }

    public static String f(int[] r9) {
        if (r9 == null) goto L7;
        String r10 = CollectionsKt.B0(UIntArray.a(r9), ", ", "[", "]", 0, null, null, 56, null);
        if (r10 == null) goto L9;
        return r10;
    L9:
        return "null";
    L7:
        return "null";
    }

    public static String g(short[] r9) {
        if (r9 == null) goto L7;
        String r10 = CollectionsKt.B0(UShortArray.a(r9), ", ", "[", "]", 0, null, null, 56, null);
        if (r10 == null) goto L9;
        return r10;
    L9:
        return "null";
    L7:
        return "null";
    }

    public static String h(long[] r9) {
        if (r9 == null) goto L7;
        String r10 = CollectionsKt.B0(ULongArray.a(r9), ", ", "[", "]", 0, null, null, 56, null);
        if (r10 == null) goto L9;
        return r10;
    L9:
        return "null";
    L7:
        return "null";
    }
}
