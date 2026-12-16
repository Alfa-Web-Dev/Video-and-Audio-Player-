package com.mbridge.msdk.foundation.download.download;

import com.mbridge.msdk.foundation.controller.c;
import com.mbridge.msdk.foundation.same.task.a;
import com.mbridge.msdk.foundation.same.task.b;

/* JADX INFO: loaded from: classes5.dex */
public class DownloadTask {
    private b mLoader;

    /* JADX INFO: renamed from: com.mbridge.msdk.foundation.download.download.DownloadTask$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    private static class DownloadTaskHolder {
        public static DownloadTask instance;

        static {
            instance = new DownloadTask(null);
        }

        private DownloadTaskHolder() {
        }
    }

    /* synthetic */ DownloadTask(AnonymousClass1 r3) {
        this();
    }

    public static DownloadTask getInstance() {
        return DownloadTaskHolder.instance;
    }

    private void init() {
        if (c.n().d() == null) goto L6;
        this.mLoader = new b(c.n().d());
        return;
    }

    public void runTask(a r3) {
        b r4 = this.mLoader;
        if (r4 == null) goto L6;
        r4.a(r3);
        return;
    }

    private DownloadTask() {
        init();
    }
}
