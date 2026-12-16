package kotlinx.serialization.json.internal;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.mbbid.out.BidResponsed;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0010\u0005\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\f\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0017\u0010\u0006\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0005H\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0017\u0010\t\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\bH\u0000¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"", BidResponsed.KEY_TOKEN, "", "c", "(B)Ljava/lang/String;", "", "a", "(C)B", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(I)C", "kotlinx-serialization-json"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class AbstractJsonLexerKt {
    public static final byte a(char r3) {
        if (r3 < '~') goto L5;
        return 0;
    L5:
        return CharMappings.f93270c[r3];
    }

    public static final char b(int r3) {
        if (r3 < 117) goto L5;
        return 0;
    L5:
        return CharMappings.f93269b[r3];
    }

    public static final String c(byte r3) {
        if (r3 != 1) goto L7;
        return "quotation mark '\"'";
    L7:
        if (r3 != 2) goto L11;
        return "string escape sequence '\\'";
    L11:
        if (r3 != 4) goto L15;
        return "comma ','";
    L15:
        if (r3 != 5) goto L19;
        return "colon ':'";
    L19:
        if (r3 != 6) goto L23;
        return "start of the object '{'";
    L23:
        if (r3 != 7) goto L27;
        return "end of the object '}'";
    L27:
        if (r3 != 8) goto L31;
        return "start of the array '['";
    L31:
        if (r3 != 9) goto L35;
        return "end of the array ']'";
    L35:
        if (r3 != 10) goto L39;
        return "end of the input";
    L39:
        if (r3 != 127) goto L42;
        return "invalid token";
    L42:
        return "valid token";
    }
}
