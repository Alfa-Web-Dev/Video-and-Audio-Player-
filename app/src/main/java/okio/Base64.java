package okio;

import com.inmobi.media.core.config.models.AdConfig;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: okio.-Base64, reason: invalid class name */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0010\u000e\n\u0002\u0010\u0012\n\u0002\b\u000f\u001a\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u001d\u0010\u0005\u001a\u00020\u0000*\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0005\u0010\u0006\" \u0010\f\u001a\u00020\u00018\u0000X\u0081\u0004¢\u0006\u0012\n\u0004\b\u0002\u0010\u0007\u0012\u0004\b\n\u0010\u000b\u001a\u0004\b\b\u0010\t\" \u0010\u000f\u001a\u00020\u00018\u0000X\u0081\u0004¢\u0006\u0012\n\u0004\b\u0005\u0010\u0007\u0012\u0004\b\u000e\u0010\u000b\u001a\u0004\b\r\u0010\t¨\u0006\u0010"}, d2 = {"", "", "a", "(Ljava/lang/String;)[B", "map", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "([B[B)Ljava/lang/String;", "[B", "getBASE64", "()[B", "getBASE64$annotations", "()V", "BASE64", "getBASE64_URL_SAFE", "getBASE64_URL_SAFE$annotations", "BASE64_URL_SAFE", "okio"}, k = 2, mv = {1, 9, 0}, xi = 48)
@JvmName
public final class Base64 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final byte[] f97233a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final byte[] f97234b = null;

    static {
        ByteString.Companion r3 = ByteString.f97265d;
        f97233a = r3.d("ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/").s();
        f97234b = r3.d("ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789-_").s();
    }

    public static final byte[] a(String r14) {
        Intrinsics.h(r14, "<this>");
        int r3 = r14.length();
    L4:
        if (r3 <= 0) goto L13;
        char r5 = r14.charAt(r3 - 1);
        if (r5 == '=') goto L12;
        if (r5 == '\n') goto L12;
        if (r5 == '\r') goto L12;
        if (r5 == ' ') goto L12;
        if (r5 != '\t') goto L13;
    L12:
        r3 = r3 - 1;
    L13:
        int r6 = (int) ((((long) r3) * 6) / 8);
        byte[] r7 = new byte[r6];
        int r8 = 0;
        int r9 = 0;
        int r10 = 0;
        int r11 = 0;
    L15:
        if (r8 >= r3) goto L53;
        char r12 = r14.charAt(r8);
        if ('A' > r12) goto L22;
        if (r12 >= '[') goto L22;
        int r13 = r12 - 'A';
    L49:
        r10 = (r10 << 6) | r13;
        r9 = r9 + 1;
        if ((r9 % 4) != 0) goto L52;
        r7[r11] = (byte) (r10 >> 16);
        int r15 = r11 + 2;
        r7[r11 + 1] = (byte) (r10 >> 8);
        r11 = r11 + 3;
        r7[r15] = (byte) r10;
    L52:
        r8 = r8 + 1;
    L22:
        if ('a' > r12) goto L27;
        if (r12 >= '{') goto L27;
        r13 = r12 - 'G';
    L27:
        if ('0' > r12) goto L32;
        if (r12 >= ':') goto L32;
        r13 = r12 + 4;
    L32:
        if (r12 != '+') goto L34;
    L48:
        r13 = 62;
        goto L49
    L34:
        if (r12 == '-') goto L48;
        if (r12 != '/') goto L39;
    L47:
        r13 = 63;
        goto L49
    L39:
        if (r12 == '_') goto L47;
        if (r12 == '\n') goto L52;
        if (r12 == '\r') goto L52;
        if (r12 == ' ') goto L52;
        if (r12 == '\t') goto L52;
        return null;
    L53:
        int r16 = r9 % 4;
        if (r16 != 1) goto L56;
        return null;
    L56:
        if (r16 != 2) goto L58;
        r7[r11] = (byte) ((r10 << 12) >> 16);
        r11 = r11 + 1;
    L62:
        if (r11 != r6) goto L64;
        return r7;
    L64:
        byte[] r17 = Arrays.copyOf(r7, r11);
        Intrinsics.g(r17, "copyOf(...)");
        return r17;
    L58:
        if (r16 != 3) goto L62;
        int r18 = r10 << 6;
        int r4 = r11 + 1;
        r7[r11] = (byte) (r18 >> 16);
        r11 = r11 + 2;
        r7[r4] = (byte) (r18 >> 8);
        goto L62
    }

    public static final String b(byte[] r11, byte[] r12) {
        Intrinsics.h(r11, "<this>");
        Intrinsics.h(r12, "map");
        byte[] r3 = new byte[((r11.length + 2) / 3) * 4];
        int r4 = r11.length - (r11.length % 3);
        int r5 = 0;
        int r6 = 0;
    L3:
        if (r5 >= r4) goto L5;
        byte r7 = r11[r5];
        int r8 = r5 + 2;
        byte r9 = r11[r5 + 1];
        r5 = r5 + 3;
        byte r10 = r11[r8];
        r3[r6] = r12[(r7 & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) >> 2];
        r3[r6 + 1] = r12[((r7 & 3) << 4) | ((r9 & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) >> 4)];
        int r13 = r6 + 3;
        r3[r6 + 2] = r12[((r9 & 15) << 2) | ((r10 & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) >> 6)];
        r6 = r6 + 4;
        r3[r13] = r12[r10 & 63];
        goto L3
    L5:
        int r14 = r11.length - r4;
        if (r14 == 1) goto L10;
        if (r14 != 2) goto L12;
        int r15 = r5 + 1;
        byte r16 = r11[r5];
        byte r17 = r11[r15];
        r3[r6] = r12[(r16 & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) >> 2];
        r3[r6 + 1] = r12[((r16 & 3) << 4) | ((r17 & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) >> 4)];
        r3[r6 + 2] = r12[(r17 & 15) << 2];
        r3[r6 + 3] = 61;
    L12:
        return _JvmPlatformKt.c(r3);
    L10:
        byte r18 = r11[r5];
        r3[r6] = r12[(r18 & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) >> 2];
        r3[r6 + 1] = r12[(r18 & 3) << 4];
        r3[r6 + 2] = 61;
        r3[r6 + 3] = 61;
        goto L12
    }

    public static /* synthetic */ String c(byte[] r3, byte[] r4, int r5, Object r6) {
        if ((r5 & 1) == 0) goto L6;
        r4 = f97233a;
    L6:
        return b(r3, r4);
    }
}
