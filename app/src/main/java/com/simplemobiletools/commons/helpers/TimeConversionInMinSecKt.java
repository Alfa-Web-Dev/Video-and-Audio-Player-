package com.simplemobiletools.commons.helpers;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.Arrays;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0004\u001a\u0017\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0015\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"", "milisec", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(I)Ljava/lang/String;", "", "millis", "a", "(J)Ljava/lang/String;", "common_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class TimeConversionInMinSecKt {
    public static final String a(long r7) {
        StringCompanionObject r3 = StringCompanionObject.f86636a;
        TimeUnit r4 = TimeUnit.MILLISECONDS;
        String r8 = String.format("%02d:%02d:%02d", Arrays.copyOf(new Object[]{Long.valueOf(r4.toHours(r7)), Long.valueOf(r4.toMinutes(r7) - TimeUnit.HOURS.toMinutes(r4.toHours(r7))), Long.valueOf(r4.toSeconds(r7) - TimeUnit.MINUTES.toSeconds(r4.toMinutes(r7)))}, 3));
        Intrinsics.g(r8, "format(...)");
        return r8;
    }

    public static final String b(int r7) {
        long r3 = r7;
        if (r7 >= 3600000) goto L5;
        StringCompanionObject r8 = StringCompanionObject.f86636a;
        TimeUnit r9 = TimeUnit.MILLISECONDS;
        String r10 = String.format("%02d:%02d", Arrays.copyOf(new Object[]{Long.valueOf(r9.toMinutes(r3) - TimeUnit.HOURS.toMinutes(r9.toHours(r3))), Long.valueOf(r9.toSeconds(r3) - TimeUnit.MINUTES.toSeconds(r9.toMinutes(r3)))}, 2));
        Intrinsics.g(r10, "format(...)");
        return r10;
    L5:
        return a(r3);
    }
}
