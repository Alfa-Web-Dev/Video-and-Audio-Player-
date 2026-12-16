package com.bytedance.sdk.openadsdk.nf;

import com.bytedance.sdk.component.utils.no;
import com.bytedance.sdk.openadsdk.utils.il;
import java.io.File;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public abstract class nf {
    protected boolean qam;

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.nf.nf$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    private class qam implements Runnable {
        private final File nf;
        final /* synthetic */ nf qam;

        /* synthetic */ qam(nf r3, File r4, AnonymousClass1 r5) {
            this(r3, r4);
        }

        @Override // java.lang.Runnable
        public void run() {
            nf.qam(this.qam, this.nf);     // Catch: Throwable -> L4
            return;
        L4:
            th = move-exception;
            com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE4gYsyNY7y6dBg==", "d/w4sQqvYuGJRtIZuB61K1PcOJsNvWvLhQ==", "Sfsj", 90);
        }

        private qam(nf r3, File r4) {
            this.qam = r3;
            this.nf = r4;
        }
    }

    public nf() {
        this.qam = false;
    }

    private void nf(File r6) throws IOException {
        if (this.qam == false) goto L12;
        List<File> r7 = no.qam(r6);
        r7.toString();
        qam(r7);
        return;
    L12:
        no.nf(r6);     // Catch: Throwable -> L8
    L10:
        qam(no.qam(r6.getParentFile()));
        return;
    L8:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE4gYsyNY7y6dBg==", "d/w4sQqvYuGJRtI=", "T+E4lguVZ+WBSdxanh61Jl8=", 56);
        goto L10
    }

    static /* synthetic */ void qam(nf r3, File r4) throws IOException {
        r3.nf(r4);
    }

    protected abstract void qam(List<File> r3);

    protected abstract boolean qam(long r3, int r4);

    protected abstract boolean qam(File r3, long r4, int r5);

    public void qam(File r3) throws IOException {
        il.lej(new qam(this, r3, null));
    }

    long nf(List<File> r5) {
        Iterator<File> r6 = r5.iterator();
        long r3 = 0;
    L4:
        if (r6.hasNext() == false) goto L6;
        r3 = r3 + r6.next().length();
        goto L4
    L6:
        return r3;
    }
}
