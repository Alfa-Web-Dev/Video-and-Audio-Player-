package okhttp3.internal.platform.android;

import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.logging.Handler;
import java.util.logging.LogRecord;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016J\b\u0010\u0005\u001a\u00020\u0004H\u0016J\u0010\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\bH\u0016¨\u0006\t"}, d2 = {"Lokhttp3/internal/platform/android/AndroidLogHandler;", "Ljava/util/logging/Handler;", "()V", CampaignEx.JSON_NATIVE_VIDEO_CLOSE, "", "flush", "publish", "record", "Ljava/util/logging/LogRecord;", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class AndroidLogHandler extends Handler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final AndroidLogHandler f97120a = null;

    static {
        f97120a = new AndroidLogHandler();
    }

    private AndroidLogHandler() {
    }

    @Override // java.util.logging.Handler
    public void close() {
    }

    @Override // java.util.logging.Handler
    public void flush() {
    }

    @Override // java.util.logging.Handler
    public void publish(LogRecord r6) {
        Intrinsics.h(r6, "record");
        AndroidLog r3 = AndroidLog.f97117a;
        String r4 = r6.getLoggerName();
        Intrinsics.g(r4, "record.loggerName");
        int r5 = AndroidLogKt.a(r6);
        String r7 = r6.getMessage();
        Intrinsics.g(r7, "record.message");
        r3.a(r4, r5, r7, r6.getThrown());
    }
}
