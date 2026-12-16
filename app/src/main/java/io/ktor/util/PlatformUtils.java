package io.ktor.util;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0010\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\t\u001a\u00020\u00048\u0006X\u0086D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u001a\u0010\f\u001a\u00020\u00048\u0006X\u0086D¢\u0006\f\n\u0004\b\n\u0010\u0006\u001a\u0004\b\u000b\u0010\bR\u001a\u0010\u000e\u001a\u00020\u00048\u0006X\u0086D¢\u0006\f\n\u0004\b\r\u0010\u0006\u001a\u0004\b\n\u0010\bR\u0017\u0010\u0010\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0006\u001a\u0004\b\u0005\u0010\bR\u001a\u0010\u0013\u001a\u00020\u00048\u0006X\u0086D¢\u0006\f\n\u0004\b\u0011\u0010\u0006\u001a\u0004\b\u0012\u0010\b¨\u0006\u0014"}, d2 = {"Lio/ktor/util/PlatformUtils;", "", "<init>", "()V", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Z", "a", "()Z", "IS_BROWSER", "c", "getIS_JVM", "IS_JVM", "d", "IS_NATIVE", "e", "IS_DEVELOPMENT_MODE", "f", "getIS_NEW_MM_ENABLED", "IS_NEW_MM_ENABLED", "ktor-utils"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class PlatformUtils {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final PlatformUtils f83923a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final boolean f83924b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final boolean f83925c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final boolean f83926d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final boolean f83927e = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final boolean f83928f = false;

    static {
        f83923a = new PlatformUtils();
        f83925c = true;
        String r3 = System.getProperty("io.ktor.development");
        boolean r4 = false;
        if (r3 != null) goto L5;
    L7:
        f83927e = r4;
        f83928f = true;
        return;
    L5:
        if (Boolean.parseBoolean(r3) != true) goto L7;
        r4 = true;
        goto L7
    }

    private PlatformUtils() {
    }

    public final boolean a() {
        return f83924b;
    }

    public final boolean b() {
        return f83927e;
    }

    public final boolean c() {
        return f83926d;
    }
}
