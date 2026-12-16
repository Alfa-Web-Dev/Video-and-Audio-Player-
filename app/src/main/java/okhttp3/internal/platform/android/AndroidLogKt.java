package okhttp3.internal.platform.android;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.logging.Level;
import java.util.logging.LogRecord;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\"\u0018\u0010\u0004\u001a\u00020\u0001*\u00020\u00008BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Ljava/util/logging/LogRecord;", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/util/logging/LogRecord;)I", "androidLevel", "okhttp"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class AndroidLogKt {
    public static final /* synthetic */ int a(LogRecord r3) {
        return b(r3);
    }

    private static final int b(LogRecord r3) {
        int r4 = r3.getLevel().intValue();
        Level r5 = Level.INFO;
        if (r4 <= r5.intValue()) goto L7;
        return 5;
    L7:
        if (r3.getLevel().intValue() != r5.intValue()) goto L10;
        return 4;
    L10:
        return 3;
    }
}
