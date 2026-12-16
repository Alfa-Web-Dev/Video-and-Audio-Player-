package okhttp3.internal.platform.android;

import android.util.Log;
import com.bytedance.sdk.component.pglcrypt.PglCryptUtils;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.logging.Level;
import java.util.logging.Logger;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import okhttp3.OkHttpClient;
import okhttp3.internal.SuppressSignatureCheck;
import okhttp3.internal.concurrent.TaskRunner;
import okhttp3.internal.http2.Http2;

/* JADX INFO: loaded from: classes7.dex */
@SuppressSignatureCheck
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000b\u0010\fJ1\u0010\u0012\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u00042\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0000¢\u0006\u0004\b\u0012\u0010\u0013J\r\u0010\u0014\u001a\u00020\n¢\u0006\u0004\b\u0014\u0010\u0003R\u001a\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00160\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0017R \u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u001a¨\u0006\u001c"}, d2 = {"Lokhttp3/internal/platform/android/AndroidLog;", "", "<init>", "()V", "", "loggerName", "d", "(Ljava/lang/String;)Ljava/lang/String;", "logger", ViewHierarchyConstants.TAG_KEY, "", "c", "(Ljava/lang/String;Ljava/lang/String;)V", "", "logLevel", PglCryptUtils.KEY_MESSAGE, "", "t", "a", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/Throwable;)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/util/concurrent/CopyOnWriteArraySet;", "Ljava/util/logging/Logger;", "Ljava/util/concurrent/CopyOnWriteArraySet;", "configuredLoggers", "", "Ljava/util/Map;", "knownLoggers", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class AndroidLog {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final AndroidLog f97117a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final CopyOnWriteArraySet f97118b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Map f97119c = null;

    static {
        f97117a = new AndroidLog();
        f97118b = new CopyOnWriteArraySet();
        LinkedHashMap r3 = new LinkedHashMap();
        Package r4 = OkHttpClient.class.getPackage();
        if (r4 == null) goto L5;
        String r5 = r4.getName();
    L6:
        if (r5 == null) goto L8;
        r3.put(r5, "OkHttp");
    L8:
        String r6 = OkHttpClient.class.getName();
        Intrinsics.g(r6, "OkHttpClient::class.java.name");
        r3.put(r6, "okhttp.OkHttpClient");
        String r7 = Http2.class.getName();
        Intrinsics.g(r7, "Http2::class.java.name");
        r3.put(r7, "okhttp.Http2");
        String r8 = TaskRunner.class.getName();
        Intrinsics.g(r8, "TaskRunner::class.java.name");
        r3.put(r8, "okhttp.TaskRunner");
        r3.put("okhttp3.mockwebserver.MockWebServer", "okhttp.MockWebServer");
        f97119c = MapsKt.y(r3);
        return;
    L5:
        r5 = null;
        goto L6
    }

    private AndroidLog() {
    }

    private final void c(String r3, String r4) {
        Logger r5 = Logger.getLogger(r3);
        if (f97118b.add(r5) == false) goto L13;
        r5.setUseParentHandlers(false);
        if (Log.isLoggable(r4, 3) == false) goto L8;
        Level r6 = Level.FINE;
    L11:
        r5.setLevel(r6);
        r5.addHandler(AndroidLogHandler.f97120a);
        return;
    L8:
        if (Log.isLoggable(r4, 4) == false) goto L10;
        r6 = Level.INFO;
        goto L11
    L10:
        r6 = Level.WARNING;
        goto L11
    }

    private final String d(String r3) {
        String r4 = (String) f97119c.get(r3);
        if (r4 == null) goto L5;
        return r4;
    L5:
        return StringsKt.L1(r3, 23);
    }

    public final void a(String r7, int r8, String r9, Throwable r10) {
        Intrinsics.h(r7, "loggerName");
        Intrinsics.h(r9, PglCryptUtils.KEY_MESSAGE);
        String r11 = d(r7);
        if (Log.isLoggable(r11, r8) == false) goto L16;
        if (r10 == null) goto L6;
        r9 = r9 + '\n' + Log.getStackTraceString(r10);
    L6:
        String r3 = r9;
        int r12 = r3.length();
        int r4 = 0;
    L7:
        if (r4 >= r12) goto L20;
        int r13 = StringsKt.s0(r3, '\n', r4, false, 4, null);
        if (r13 != (-1)) goto L12;
        r13 = r12;
    L12:
        int r5 = Math.min(r13, r4 + 4000);
        String r6 = r3.substring(r4, r5);
        Intrinsics.g(r6, "this as java.lang.String…ing(startIndex, endIndex)");
        Log.println(r8, r11, r6);
        if (r5 >= r13) goto L14;
        r4 = r5;
        goto L12
    L14:
        r4 = r5 + 1;
        goto L7
    L20:
        return;
    }

    public final void b() {
        Iterator r3 = f97119c.entrySet().iterator();
    L4:
        if (r3.hasNext() == false) goto L6;
        Map.Entry r4 = (Map.Entry) r3.next();
        c((String) r4.getKey(), (String) r4.getValue());
        goto L4
    }
}
