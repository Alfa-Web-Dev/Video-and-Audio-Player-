package com.rocks.themelibrary;

import android.text.TextUtils;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0006\u001a#\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u001f\u0010\u0007\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0002\u001a\u00020\u0000¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"", "strDate", "dateFormat", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/lang/String;Ljava/lang/String;)J", "millis", "a", "(JLjava/lang/String;)Ljava/lang/String;", "themelibrary_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class DateAndTimeUtilsKt {
    public static final String a(long r3, String r4) {
        Intrinsics.h(r4, "dateFormat");
        String r5 = new SimpleDateFormat(r4, Locale.getDefault()).format(new Date(r3));     // Catch: Exception -> L5
        Intrinsics.e(r5);     // Catch: Exception -> L5
        return r5;
    L5:
        e = move-exception;
        e.printStackTrace();
        return "";
    }

    public static final long b(String r3, String r4) {
        Intrinsics.h(r4, "dateFormat");
        if (TextUtils.isEmpty(r3) == true) goto L12;
        Date r5 = new SimpleDateFormat(r4).parse(r3);     // Catch: Exception -> L10 Throwable -> L13
        if (r5 == null) goto L12;
        return r5.getTime();
    L10:
        e = move-exception;
        e.printStackTrace();     // Catch: Throwable -> L13
    L12:
        return 0;
    }
}
