package com.bytedance.sdk.openadsdk.qz;

import android.content.Context;
import android.os.HandlerThread;
import com.bytedance.sdk.component.xi.qam.wc;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public interface nf {
    boolean allowHighUploadReport();

    Context getContext();

    wc getHandler();

    int getHighUploadIntervalTime();

    int getOnceLogCount();

    int getOnceLogInterval();

    HandlerThread getSafeHandlerThread(String r3, int r4);

    int getUploadIntervalTime();

    boolean isMonitorOpen();

    void onMonitorUpload(List<com.bytedance.sdk.openadsdk.qz.nf.qam> r3);

    boolean useNewDb();
}
