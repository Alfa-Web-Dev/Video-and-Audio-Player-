package io.ktor.util;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0010\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0019\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0011\u0010\u0006\u001a\u00020\u0005*\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"", "", "a", "(C)Z", "", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/lang/String;)[C", "ktor-utils"}, k = 2, mv = {1, 6, 0}, xi = 48)
public final class CharsetKt {
    public static final boolean a(char r3) {
        if (Character.toLowerCase(r3) != r3) goto L6;
        return true;
    L6:
        return false;
    }

    public static final char[] b(String r4) {
        Intrinsics.h(r4, "<this>");
        int r3 = r4.length();
        char[] r5 = new char[r3];
        int r6 = 0;
    L3:
        if (r6 >= r3) goto L5;
        r5[r6] = r4.charAt(r6);
        r6 = r6 + 1;
        goto L3
    L5:
        return r5;
    }
}
