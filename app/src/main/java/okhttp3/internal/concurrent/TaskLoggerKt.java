package okhttp3.internal.concurrent;

import androidx.media3.common.PlaybackException;
import com.bytedance.sdk.component.pglcrypt.PglCryptUtils;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import cz.msebera.android.httpclient.message.TokenParser;
import java.util.Arrays;
import java.util.logging.Logger;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0004\u001a'\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\b\u001a\u0015\u0010\u000b\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lokhttp3/internal/concurrent/Task;", "task", "Lokhttp3/internal/concurrent/TaskQueue;", "queue", "", PglCryptUtils.KEY_MESSAGE, "", "c", "(Lokhttp3/internal/concurrent/Task;Lokhttp3/internal/concurrent/TaskQueue;Ljava/lang/String;)V", "", "ns", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(J)Ljava/lang/String;", "okhttp"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class TaskLoggerKt {
    public static final /* synthetic */ void a(Task r3, TaskQueue r4, String r5) {
        c(r3, r4, r5);
    }

    public static final String b(long r12) {
        if (r12 > (-999500000)) goto L6;
        String r13 = ((r12 - ((long) 500000000)) / ((long) 1000000000)) + " s ";
    L18:
        StringCompanionObject r14 = StringCompanionObject.f86636a;
        String r15 = String.format("%6s", Arrays.copyOf(new Object[]{r13}, 1));
        Intrinsics.g(r15, "format(format, *args)");
        return r15;
    L6:
        if (r12 > (-999500)) goto L9;
        r13 = ((r12 - ((long) 500000)) / ((long) PlaybackException.CUSTOM_ERROR_CODE_BASE)) + " ms";
        goto L18
    L9:
        if (r12 > 0) goto L12;
        r13 = ((r12 - ((long) 500)) / ((long) 1000)) + " µs";
        goto L18
    L12:
        if (r12 >= 999500) goto L15;
        r13 = ((r12 + ((long) 500)) / ((long) 1000)) + " µs";
        goto L18
    L15:
        if (r12 >= 999500000) goto L17;
        r13 = ((r12 + ((long) 500000)) / ((long) PlaybackException.CUSTOM_ERROR_CODE_BASE)) + " ms";
        goto L18
    L17:
        r13 = ((r12 + ((long) 500000000)) / ((long) 1000000000)) + " s ";
        goto L18
    }

    private static final void c(Task r3, TaskQueue r4, String r5) {
        Logger r6 = TaskRunner.f96711h.a();
        StringBuilder r7 = new StringBuilder();
        r7.append(r4.f());
        r7.append(TokenParser.SP);
        StringCompanionObject r8 = StringCompanionObject.f86636a;
        String r9 = String.format("%-22s", Arrays.copyOf(new Object[]{r5}, 1));
        Intrinsics.g(r9, "format(format, *args)");
        r7.append(r9);
        r7.append(": ");
        r7.append(r3.b());
        r6.fine(r7.toString());
    }
}
