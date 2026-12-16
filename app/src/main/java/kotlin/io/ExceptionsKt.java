package kotlin.io;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.io.File;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\u001a+\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u00002\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\u0002¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Ljava/io/File;", "file", "other", "", "reason", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/io/File;Ljava/io/File;Ljava/lang/String;)Ljava/lang/String;", "kotlin-stdlib"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class ExceptionsKt {
    public static final /* synthetic */ String a(File r3, File r4, String r5) {
        return b(r3, r4, r5);
    }

    private static final String b(File r3, File r4, String r5) {
        StringBuilder r6 = new StringBuilder(r3.toString());
        if (r4 == null) goto L5;
        r6.append(" -> " + r4);
    L5:
        if (r5 == null) goto L7;
        r6.append(": " + r5);
    L7:
        String r7 = r6.toString();
        Intrinsics.g(r7, "toString(...)");
        return r7;
    }
}
