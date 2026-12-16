package kotlin.text;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0010\u000e\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/lang/String;)Z", "kotlin-stdlib"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension
public final class HexFormatKt {
    public static final /* synthetic */ boolean a(String r3) {
        return b(r3);
    }

    private static final boolean b(String r4) {
        int r3 = 0;
    L4:
        if (r3 >= r4.length()) goto L13;
        char r5 = r4.charAt(r3);
        if (Intrinsics.j(r5, 128) >= 0) goto L11;
        if (Character.isLetter(r5) == true) goto L17;
        r3 = r3 + 1;
        goto L4
    L17:
        return true;
    L11:
        return true;
    L13:
        return false;
    }
}
