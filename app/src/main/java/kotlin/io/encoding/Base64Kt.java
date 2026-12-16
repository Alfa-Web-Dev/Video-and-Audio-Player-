package kotlin.io.encoding;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0010\u0015\n\u0002\b\b\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0001¢\u0006\u0004\b\u0003\u0010\u0004\"\u0014\u0010\b\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007\"\u0014\u0010\f\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000b\"\u0014\u0010\u000e\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0007\"\u0014\u0010\u0010\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u000b¨\u0006\u0011"}, d2 = {"", "symbol", "", "e", "(I)Z", "", "a", "[B", "base64EncodeMap", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "[I", "base64DecodeMap", "c", "base64UrlEncodeMap", "d", "base64UrlDecodeMap", "kotlin-stdlib"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension
public final class Base64Kt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final byte[] f86504a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int[] f86505b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final byte[] f86506c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int[] f86507d = null;

    static {
        byte[] r3 = {65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 43, 47};
        f86504a = r3;
        int[] r4 = new int[256];
        ArraysKt.z(r4, -1, 0, 0, 6, null);
        r4[61] = -2;
        int r5 = r3.length;
        int r6 = 0;
        int r7 = 0;
        int r8 = 0;
    L3:
        if (r7 >= r5) goto L5;
        r4[r3[r7]] = r8;
        r7 = r7 + 1;
        r8 = r8 + 1;
        goto L3
    L5:
        f86505b = r4;
        byte[] r9 = {65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 45, 95};
        f86506c = r9;
        int[] r10 = new int[256];
        ArraysKt.z(r10, -1, 0, 0, 6, null);
        r10[61] = -2;
        int r11 = r9.length;
        int r12 = 0;
    L6:
        if (r6 >= r11) goto L8;
        r10[r9[r6]] = r12;
        r6 = r6 + 1;
        r12 = r12 + 1;
        goto L6
    L8:
        f86507d = r10;
    }

    public static final /* synthetic */ int[] a() {
        return f86505b;
    }

    public static final /* synthetic */ byte[] b() {
        return f86504a;
    }

    public static final /* synthetic */ int[] c() {
        return f86507d;
    }

    public static final /* synthetic */ byte[] d() {
        return f86506c;
    }

    public static final boolean e(int r3) {
        if (r3 < 0) goto L9;
        int[] r4 = f86505b;
        if (r3 < r4.length) goto L6;
        return false;
    L6:
        if (r4[r3] == (-1)) goto L12;
        return true;
    L12:
        return false;
    L9:
        return false;
    }
}
