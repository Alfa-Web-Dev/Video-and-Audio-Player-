package com.bytedance.sdk.component.xi.nf;

import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.text.TextUtils;
import androidx.documentfile.provider.b;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.Future;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.RunnableFuture;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
public class no extends ThreadPoolExecutor implements AutoCloseable {
    private boolean jdl;
    private int lej;
    private int nf;
    private final String qam;
    private int sh;

    public static class qam {
        private long jdl;
        private int lej;
        private int nf;
        private ThreadFactory nih;
        private TimeUnit no;
        private String qam;
        private boolean qgq;
        private int sh;
        private boolean wc;
        private BlockingQueue<Runnable> xi;

        public qam() {
            this.qam = "cache";
            this.nf = 4;
            this.lej = 100;
            this.sh = 0;
            this.jdl = 30000;
            this.wc = false;
            this.no = TimeUnit.MILLISECONDS;
            this.qgq = false;
            this.xi = new PriorityBlockingQueue();
            this.nih = null;
        }

        static /* synthetic */ TimeUnit lej(qam r3) {
            return r3.no;
        }

        static /* synthetic */ long nf(qam r3) {
            return r3.jdl;
        }

        static /* synthetic */ boolean nih(qam r3) {
            return r3.wc;
        }

        static /* synthetic */ int no(qam r3) {
            return r3.lej;
        }

        static /* synthetic */ int qam(qam r3) {
            return r3.nf;
        }

        static /* synthetic */ int qgq(qam r3) {
            return r3.sh;
        }

        static /* synthetic */ String wc(qam r3) {
            return r3.qam;
        }

        static /* synthetic */ boolean xi(qam r3) {
            return r3.qgq;
        }

        public qam jdl(int r3) {
            return this;
        }

        public qam sh(int r3) {
            return this;
        }

        static /* synthetic */ ThreadFactory jdl(qam r3) {
            return r3.nih;
        }

        static /* synthetic */ BlockingQueue sh(qam r3) {
            return r3.xi;
        }

        public qam lej(int r3) {
            this.sh = r3;
            return this;
        }

        public qam nf(int r3) {
            this.lej = r3;
            return this;
        }

        public qam qam(String r3) {
            this.qam = r3;
            return this;
        }

        public qam nf(boolean r3) {
            this.qgq = r3;
            return this;
        }

        public qam qam(int r3) {
            this.nf = r3;
            return this;
        }

        public qam qam(long r3) {
            this.jdl = r3;
            return this;
        }

        public qam qam(boolean r3) {
            this.wc = r3;
            return this;
        }

        public qam qam(BlockingQueue<Runnable> r3) {
            this.xi = r3;
            return this;
        }

        public no qam() {
            if (this.nih != null) goto L6;
            this.nih = new jdl(this.qam);
        L6:
            if (this.nf >= 0) goto L9;
            this.nf = 8;
        L9:
            if (this.nf != 0) goto L12;
            this.xi = new SynchronousQueue();
        L12:
            if (this.xi != null) goto L15;
            this.xi = new LinkedBlockingQueue();
        L15:
            if (this.lej <= 100) goto L17;
            this.lej = 100;
        L17:
            int r3 = this.lej;
            int r4 = this.nf;
            if (r3 >= r4) goto L21;
            this.lej = r4;
        L21:
            return new no(this, null);
        }
    }

    /* synthetic */ no(qam r3, AnonymousClass1 r4) {
        this(r3);
    }

    private void lej() {
    L13:
        e = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(e, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE5gZsi1a6mOFArs=", "a+8qoQuubMaEethSgDS4LVj7OZoR", "UuAuhwa9esK0RfpclCWoOl7vKQ==", Sdk.SDKError.Reason.TPAT_ERROR_VALUE);
        e.getMessage();
        return;
    L3:
        if (this.nf != 0) goto L6;
        return;
    L6:
        if (getCorePoolSize() >= this.lej) goto L20;
        int r3 = getQueue().size();     // Catch: Exception -> L13
        if (getActiveCount() >= this.nf) goto L10;
        return;
    L10:
        if (r3 < this.sh) goto L22;
        setCorePoolSize(this.lej);     // Catch: Exception -> L13
        return;
    L22:
        return;
    }

    private void sh() {
    L11:
        e = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(e, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE5gZsi1a6mOFArs=", "a+8qoQuubMaEethSgDS4LVj7OZoR", "SespgAC5XcijRcVYuBmyLVrq", 142);
        e.getMessage();
        return;
    L3:
        if (this.nf != 0) goto L6;
        return;
    L6:
        if (getCorePoolSize() > this.nf) goto L8;
        return;
    L8:
        if (getQueue().size() != 0) goto L19;
        setCorePoolSize(this.nf);     // Catch: Exception -> L11
        return;
    }

    @Override // java.util.concurrent.ThreadPoolExecutor
    protected void afterExecute(Runnable r5, Throwable r6) {
        boolean r3 = r5 instanceof lej;
        if (r3 == false) goto L5;
        ((lej) r5).setAfterTimestamp(SystemClock.elapsedRealtime());
    L5:
        super.afterExecute(r5, r6);
        if (r3 == false) goto L8;
        lej r7 = (lej) r5;
        r7.getName();
        r7.getPriority();
        r7.getSubmitTimestamp();
        r7.getBeforeTimestamp();
        r7.getAfterTimestamp();
    L8:
        sh();
    }

    @Override // java.util.concurrent.ThreadPoolExecutor
    protected void beforeExecute(Thread r4, Runnable r5) {
        if ((r5 instanceof lej) == false) goto L5;
        ((lej) r5).setBeforeTimestamp(SystemClock.elapsedRealtime());
    L5:
        super.beforeExecute(r4, r5);
    }

    @Override // java.lang.AutoCloseable
    public /* synthetic */ void close() {
        b.a(this);
    }

    @Override // java.util.concurrent.ThreadPoolExecutor, java.util.concurrent.Executor
    public void execute(final Runnable r6) {
        if ((r6 instanceof lej) == true) goto L6;
        final String r3 = "unknown";
        r6 = new AnonymousClass2(this, r3, r6);
    L6:
        if ("cache".equals(this.qam) == true) goto L14;
        String r4 = Thread.currentThread().getName();
        if (TextUtils.isEmpty(r4) == true) goto L14;
        if (r4.startsWith(jdl.qam(this.qam)) == false) goto L14;
        com.bytedance.sdk.component.xi.nf.qam r5 = sh.qam();
        if (r5 == null) goto L14;
        r5.qam(this, (lej) r6);
    L14:
        ((lej) r6).setSubmitTimestamp(SystemClock.elapsedRealtime());
        super.execute(r6);     // Catch: Throwable -> L18
        lej();
        return;
    L18:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE5gZsi1a6mOFArs=", "a+8qoQuubMaEethSgDS4LVj7OZoR", "XvYolhaobA==", 203);
        qam(r6, th);
    }

    public boolean nf() {
        return this.jdl;
    }

    public void qam(qam r6) {
    L7:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE5gZsi1a6mOFArs=", "a+8qoQuubMaEethSgDS4LVj7OZoR", "Tv4plBe5SsiOTN5a", 72);
        th.getMessage();
    L12:
        qam.wc(r6);
        qam.qam(r6);
        qam.no(r6);
        qam.nf(r6);
        qam.qgq(r6);
        qam.xi(r6);
        qam.sh(r6);
        return;
    L3:
        if (qam.qam(r6) >= 0) goto L5;
    L9:
        this.lej = qam.no(r6);     // Catch: Throwable -> L7
        this.sh = qam.qgq(r6);     // Catch: Throwable -> L7
        allowCoreThreadTimeOut(qam.nih(r6));     // Catch: Throwable -> L7
        this.jdl = qam.xi(r6);     // Catch: Throwable -> L7
        goto L12
    L5:
        if (this.nf == qam.qam(r6)) goto L9;
        int r3 = qam.qam(r6);     // Catch: Throwable -> L7
        this.nf = r3;     // Catch: Throwable -> L7
        setCorePoolSize(r3);     // Catch: Throwable -> L7
        goto L9
    }

    @Override // java.util.concurrent.ThreadPoolExecutor, java.util.concurrent.ExecutorService
    public void shutdown() {
        if ("aidl".equals(this.qam) == false) goto L5;
        return;
    L5:
        super.shutdown();
    }

    @Override // java.util.concurrent.ThreadPoolExecutor, java.util.concurrent.ExecutorService
    public List<Runnable> shutdownNow() {
        if ("aidl".equals(this.qam) == false) goto L7;
        return Collections.EMPTY_LIST;
    L7:
        return super.shutdownNow();
    }

    @Override // java.util.concurrent.AbstractExecutorService, java.util.concurrent.ExecutorService
    public Future<?> submit(Runnable r4) {
        r4.getClass();
        final RunnableFuture r3 = newTaskFor(r4, null);
        if ((r4 instanceof lej) == false) goto L5;
        lej r5 = (lej) r4;
        final int r6 = r5.getPriority();
        final String r7 = r5.getName();
    L6:
        if (r6 != 0) goto L8;
    L9:
        new RuntimeException();
    L10:
        execute(new AnonymousClass1(this, r7, r6, r3));
        return r3;
    L8:
        if (TextUtils.isEmpty(r7) == false) goto L10;
    L5:
        r6 = 6;
        r7 = "";
        goto L6
    }

    private no(qam r9) {
        super(qam.qam(r9), Integer.MAX_VALUE, qam.nf(r9), qam.lej(r9), qam.sh(r9), qam.jdl(r9));
        this.jdl = false;
        qam.wc(r9);
        qam.qam(r9);
        qam.no(r9);
        qam.nf(r9);
        qam.qgq(r9);
        qam.xi(r9);
        qam.sh(r9);
        this.qam = qam.wc(r9);
        this.nf = qam.qam(r9);
        this.lej = qam.no(r9);
        this.sh = qam.qgq(r9);
        allowCoreThreadTimeOut(qam.nih(r9));
        this.jdl = qam.xi(r9);
    }

    private void qam(Runnable r4, Throwable r5) {
    L8:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE5gZsi1a6mOFArs=", "a+8qoQuubMaEethSgDS4LVj7OZoR", "VOAIjQa/fNOFbNZUgBSk", 225);
        return;
    L3:
        if (Looper.myLooper() != Looper.getMainLooper()) goto L11;
        Handler r6 = sh.nf();     // Catch: Throwable -> L8
        if (r6 == null) goto L10;
        r6.post(r4);     // Catch: Throwable -> L8
        return;
    L10:
        return;
    L11:
        r4.run();     // Catch: Throwable -> L8
    }

    public int qam() {
        return this.lej;
    }
}
