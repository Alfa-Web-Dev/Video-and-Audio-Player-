package com.malmstein.fenster.cromecast;

import android.util.Log;
import com.bytedance.sdk.component.pglcrypt.PglCryptUtils;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J+\u0010\n\u001a\u00020\t2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u000f\u001a\u00020\f8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u0010"}, d2 = {"Lcom/malmstein/fenster/cromecast/AppLog;", "", "<init>", "()V", "", ViewHierarchyConstants.TAG_KEY, PglCryptUtils.KEY_MESSAGE, "", "e", "", "a", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Z", "DEBUG_MODE", "texture_library_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AppLog {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final AppLog f50407a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final boolean f50408b = false;

    static {
        f50407a = new AppLog();
    }

    private AppLog() {
    }

    public final void a(String r3, String r4, Throwable r5) {
        if (f50408b == false) goto L7;
        if (r4 == null) goto L8;
        Log.e(r3, r4, r5);
        return;
    L8:
        return;
    }
}
