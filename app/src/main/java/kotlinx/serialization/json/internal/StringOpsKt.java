package kotlinx.serialization.json.internal;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import cz.msebera.android.httpclient.message.TokenParser;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0010\b\n\u0000\n\u0002\u0010\f\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0007\n\u0002\u0010\u0012\n\u0002\b\u0004\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u001f\u0010\n\u001a\u00020\t*\u00060\u0005j\u0002`\u00062\u0006\u0010\b\u001a\u00020\u0007H\u0000¢\u0006\u0004\b\n\u0010\u000b\u001a\u0015\u0010\r\u001a\u0004\u0018\u00010\f*\u00020\u0007H\u0000¢\u0006\u0004\b\r\u0010\u000e\"(\u0010\u0016\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u000f8\u0000X\u0081\u0004¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u0012\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0012\u0010\u0013\"\u001a\u0010\u001a\u001a\u00020\u00178\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0018\u001a\u0004\b\u0010\u0010\u0019¨\u0006\u001b"}, d2 = {"", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "", "e", "(I)C", "Ljava/lang/StringBuilder;", "Lkotlin/text/StringBuilder;", "", "value", "", "c", "(Ljava/lang/StringBuilder;Ljava/lang/String;)V", "", "d", "(Ljava/lang/String;)Ljava/lang/Boolean;", "", "a", "[Ljava/lang/String;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()[Ljava/lang/String;", "getESCAPE_STRINGS$annotations", "()V", "ESCAPE_STRINGS", "", "[B", "()[B", "ESCAPE_MARKERS", "kotlinx-serialization-json"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class StringOpsKt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String[] f93374a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final byte[] f93375b = null;

    static {
        String[] r3 = new String[93];
        int r4 = 0;
        int r5 = 0;
    L4:
        if (r5 >= 32) goto L6;
        r3[r5] = "\\u" + e(r5 >> 12) + e(r5 >> 8) + e(r5 >> 4) + e(r5);
        r5 = r5 + 1;
        goto L4
    L6:
        r3[34] = "\\\"";
        r3[92] = "\\\\";
        r3[9] = "\\t";
        r3[8] = "\\b";
        r3[10] = "\\n";
        r3[13] = "\\r";
        r3[12] = "\\f";
        f93374a = r3;
        byte[] r6 = new byte[93];
    L7:
        if (r4 >= 32) goto L9;
        r6[r4] = 1;
        r4 = r4 + 1;
        goto L7
    L9:
        r6[34] = 34;
        r6[92] = 92;
        r6[9] = 116;
        r6[8] = 98;
        r6[10] = 110;
        r6[13] = 114;
        r6[12] = 102;
        f93375b = r6;
    }

    public static final byte[] a() {
        return f93375b;
    }

    public static final String[] b() {
        return f93374a;
    }

    public static final void c(StringBuilder r7, String r8) {
        Intrinsics.h(r7, "<this>");
        Intrinsics.h(r8, "value");
        r7.append(TokenParser.DQUOTE);
        int r3 = r8.length();
        int r4 = 0;
        int r5 = 0;
    L3:
        if (r4 >= r3) goto L10;
        char r6 = r8.charAt(r4);
        String[] r9 = f93374a;
        if (r6 >= r9.length) goto L9;
        if (r9[r6] == null) goto L9;
        r7.append(r8, r5, r4);
        r7.append(r9[r6]);
        r5 = r4 + 1;
    L9:
        r4 = r4 + 1;
        goto L3
    L10:
        if (r5 == 0) goto L12;
        r7.append(r8, r5, r8.length());
    L13:
        r7.append(TokenParser.DQUOTE);
        return;
    L12:
        r7.append(r8);
        goto L13
    }

    public static final Boolean d(String r3) {
        Intrinsics.h(r3, "<this>");
        if (StringsKt.L(r3, "true", true) == false) goto L7;
        return Boolean.TRUE;
    L7:
        if (StringsKt.L(r3, "false", true) == true) goto L9;
        return null;
    L9:
        return Boolean.FALSE;
    }

    private static final char e(int r3) {
        int r4 = r3 & 15;
        if (r4 >= 10) goto L7;
        int r5 = r4 + 48;
    L6:
        return (char) r5;
    L7:
        r5 = r4 + 87;
        goto L6
    }
}
