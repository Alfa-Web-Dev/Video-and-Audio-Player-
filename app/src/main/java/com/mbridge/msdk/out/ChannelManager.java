package com.mbridge.msdk.out;

import android.text.TextUtils;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.same.net.Aa;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes5.dex */
public class ChannelManager {
    public ChannelManager() {
    }

    public static void setChannel(String r4) {
    L6:
        th = move-exception;
        th.printStackTrace();
        return;
    L3:
        if (TextUtils.isEmpty(r4) == true) goto L11;
        Aa r3 = new Aa();     // Catch: Throwable -> L6
        Method r5 = Aa.class.getDeclaredMethod(DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, new Class[]{String.class});     // Catch: Throwable -> L6
        r5.setAccessible(true);     // Catch: Throwable -> L6
        r5.invoke(r3, new Object[]{r4});     // Catch: Throwable -> L6
        return;
    }
}
