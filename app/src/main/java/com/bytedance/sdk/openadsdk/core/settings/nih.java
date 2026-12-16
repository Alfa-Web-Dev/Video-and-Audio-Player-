package com.bytedance.sdk.openadsdk.core.settings;

import android.content.Context;
import android.os.SystemClock;
import androidx.annotation.Nullable;
import androidx.media3.muxer.WebmConstants;
import com.bytedance.sdk.component.utils.vpf;
import com.bytedance.sdk.openadsdk.core.xp;
import com.bytedance.sdk.openadsdk.utils.il;
import com.bytedance.sdk.openadsdk.utils.mug;
import com.facebook.internal.FacebookRequestErrorClassification;
import com.vungle.ads.internal.protos.Sdk;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Properties;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes3.dex */
public abstract class nih implements jdl {
    private boolean dvi;
    private final Object jdl;
    private final ConcurrentHashMap<String, Object> lej;
    private final qam nih;
    private final String no;
    private Properties qgq;
    private final Object sh;
    private final CountDownLatch wc;
    private volatile boolean xi;

    public class nf implements jdl.qam {
        private final Object lej;
        private final Map<String, Object> nf;
        final /* synthetic */ nih qam;

        public nf(nih r3) {
            this.qam = r3;
            this.nf = new HashMap();
            this.lej = new Object();
        }

        @Override // com.bytedance.sdk.openadsdk.core.settings.jdl.qam
        public void qam() {
            Properties r3 = new Properties();
            Object r4 = this.lej;
            monitor-enter(r4);
            r3.putAll(nih.qam(this.qam));     // Catch: Throwable -> L18
            Iterator<Map.Entry<String, Object>> r5 = this.nf.entrySet().iterator();     // Catch: Throwable -> L18
            boolean r6 = false;
        L6:
            if (r5.hasNext() == false) goto L25;
            Map.Entry<String, Object> r7 = r5.next();     // Catch: Throwable -> L18
            String r8 = r7.getKey();     // Catch: Throwable -> L18
            Object r9 = r7.getValue();     // Catch: Throwable -> L18
            if (r9 == this) goto L22;
            if (r9 == null) goto L22;
            if (r3.containsKey(r8) == false) goto L20;
            Object r10 = r3.get(r8);     // Catch: Throwable -> L18
            if (r10 == null) goto L20;
            if (r10.equals(r9) == true) goto L6;
        L20:
            r3.put(r8, String.valueOf(r9));     // Catch: Throwable -> L18
        L24:
            r6 = true;
        L22:
            if (r3.containsKey(r8) == false) goto L6;
            r3.remove(r8);     // Catch: Throwable -> L18
            goto L24
        L25:
            this.nf.clear();     // Catch: Throwable -> L18
            if (r6 == false) goto L28;
            nih.qam(this.qam, r3);     // Catch: Throwable -> L18
            nih.nf(this.qam, r3);     // Catch: Throwable -> L18
            nih.nf(this.qam).clear();     // Catch: Throwable -> L18
            nih.qam(this.qam, false);     // Catch: Throwable -> L18
        L28:
            monitor-exit(r4);     // Catch: Throwable -> L18
            return;
        L18:
            th = move-exception;
            throw th;
        }

        @Override // com.bytedance.sdk.openadsdk.core.settings.jdl.qam
        public jdl.qam qam(String r3, String r4) {
            Object r5 = this.lej;
            monitor-enter(r5);
            this.nf.put(r3, r4);     // Catch: Throwable -> L7
            monitor-exit(r5);     // Catch: Throwable -> L7
            return this;
        L7:
            th = move-exception;
            throw th;
        }

        @Override // com.bytedance.sdk.openadsdk.core.settings.jdl.qam
        public jdl.qam qam(String r3, int r4) {
            Object r5 = this.lej;
            monitor-enter(r5);
            this.nf.put(r3, Integer.valueOf(r4));     // Catch: Throwable -> L7
            monitor-exit(r5);     // Catch: Throwable -> L7
            return this;
        L7:
            th = move-exception;
            throw th;
        }

        @Override // com.bytedance.sdk.openadsdk.core.settings.jdl.qam
        public jdl.qam qam(String r3, long r4) {
            Object r5 = this.lej;
            monitor-enter(r5);
            this.nf.put(r3, Long.valueOf(r4));     // Catch: Throwable -> L7
            monitor-exit(r5);     // Catch: Throwable -> L7
            return this;
        L7:
            th = move-exception;
            throw th;
        }

        @Override // com.bytedance.sdk.openadsdk.core.settings.jdl.qam
        public jdl.qam qam(String r3) {
            Object r4 = this.lej;
            monitor-enter(r4);
            this.nf.put(r3, this);     // Catch: Throwable -> L7
            monitor-exit(r4);     // Catch: Throwable -> L7
            return this;
        L7:
            th = move-exception;
            throw th;
        }

        @Override // com.bytedance.sdk.openadsdk.core.settings.jdl.qam
        public jdl.qam qam(String r3, float r4) {
            Object r5 = this.lej;
            monitor-enter(r5);
            this.nf.put(r3, Float.valueOf(r4));     // Catch: Throwable -> L7
            monitor-exit(r5);     // Catch: Throwable -> L7
            return this;
        L7:
            th = move-exception;
            throw th;
        }

        @Override // com.bytedance.sdk.openadsdk.core.settings.jdl.qam
        public jdl.qam qam(String r3, boolean r4) {
            Object r5 = this.lej;
            monitor-enter(r5);
            this.nf.put(r3, Boolean.valueOf(r4));     // Catch: Throwable -> L7
            monitor-exit(r5);     // Catch: Throwable -> L7
            return this;
        L7:
            th = move-exception;
            throw th;
        }
    }

    public interface qam {
        void nf();

        void qam();
    }

    public nih(qam r4) {
        this.lej = new ConcurrentHashMap();
        this.sh = new Object();
        this.jdl = new Object();
        this.wc = new CountDownLatch(1);
        this.qgq = new Properties();
        this.xi = false;
        String r3 = qam();
        this.no = r3;
        this.nih = r4;
        final String r5 = "SetL_" + r3;
        il.qam(new AnonymousClass1(this, r5));
    }

    static /* synthetic */ Properties nf(nih r3, Properties r4) {
        r3.qgq = r4;
        return r4;
    }

    @Nullable
    private File no() {
        Context r3 = xp.qam();
        if (r3 != null) goto L5;
        return null;
    L5:
        return new File(r3.getFilesDir(), this.no);
    }

    static /* synthetic */ Properties qam(nih r3) {
        return r3.qgq;
    }

    private void wc() {
        if (this.dvi == false) goto L8;
        if (xp.qam() == null) goto L8;
        qam(true);
    L8:
        if (this.xi == true) goto L20;
        SystemClock.elapsedRealtime();     // Catch: InterruptedException -> L15
        if (il.wc() == false) goto L12;
        int r3 = 4;
    L13:
        this.wc.await(r3, TimeUnit.SECONDS);     // Catch: InterruptedException -> L15
        return;
    L12:
        r3 = 8;
    L15:
        e = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V/SiBF7VnwJM=", "aOs5gQqybtSwWNhNvhSwJ0jnOZoRpQ==", "WvksnBeQZsaET9NxgxKrLV8=", 91);
        vpf.qam("SdkSettings.Prop", "awaitLoadedLocked: ", e);
        return;
    }

    protected void jdl() {
        qam r3 = this.nih;
        if (r3 == null) goto L6;
        r3.nf();
        return;
    }

    public boolean lej() {
        return this.xi;
    }

    protected abstract String qam();

    public void sh() {
        File r3 = no();
        if (r3 != null) goto L5;
        return;
    L5:
        if (r3.exists() == false) goto L9;
        r3.delete();
        return;
    }

    static /* synthetic */ ConcurrentHashMap nf(nih r3) {
        return r3.lej;
    }

    static /* synthetic */ void qam(nih r3, Properties r4) {
        r3.qam(r4);
    }

    static /* synthetic */ boolean qam(nih r3, boolean r4) {
        r3.dvi = r4;
        return r4;
    }

    public jdl.qam nf() {
        return new nf(this);
    }

    public String qam(String r3, String r4) {
        if (r3 != null) goto L4;
    L8:
        return r4;
    L4:
        if (r3.isEmpty() == true) goto L8;
        wc();
        return this.qgq.getProperty(r3, r4);
    }

    public int qam(String r5, int r6) {
        if (r5 != null) goto L4;
    L11:
        return r6;
    L4:
        if (r5.isEmpty() == true) goto L11;
        wc();
        return Integer.parseInt(this.qgq.getProperty(r5, String.valueOf(r6)));
    L9:
        e = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V/SiBF7VnwJM=", "aOs5gQqybtSwWNhNvhSwJ0jnOZoRpQ==", "XOs5vA2o", 108);
        vpf.qam("SdkSettings.Prop", "", e);
        goto L11
    }

    public long qam(String r5, long r6) {
        if (r5 != null) goto L4;
    L11:
        return r6;
    L4:
        if (r5.isEmpty() == true) goto L11;
        wc();
        return Long.parseLong(this.qgq.getProperty(r5, String.valueOf(r6)));
    L9:
        e = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V/SiBF7VnwJM=", "aOs5gQqybtSwWNhNvhSwJ0jnOZoRpQ==", "XOs5uQyybg==", Sdk.SDKError.Reason.INVALID_METRICS_ENDPOINT_VALUE);
        vpf.qam("SdkSettings.Prop", "", e);
        goto L11
    }

    public float qam(String r5, float r6) {
        if (r5 != null) goto L4;
    L11:
        return r6;
    L4:
        if (r5.isEmpty() == true) goto L11;
        wc();
        return Float.parseFloat(this.qgq.getProperty(r5, String.valueOf(r6)));
    L9:
        e = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V/SiBF7VnwJM=", "aOs5gQqybtSwWNhNvhSwJ0jnOZoRpQ==", "XOs5sw+zaNM=", 142);
        vpf.qam("SdkSettings.Prop", "", e);
        goto L11
    }

    public boolean qam(String r5, boolean r6) {
        if (r5 != null) goto L4;
    L11:
        return r6;
    L4:
        if (r5.isEmpty() == true) goto L11;
        wc();
        return Boolean.parseBoolean(this.qgq.getProperty(r5, String.valueOf(r6)));
    L9:
        e = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V/SiBF7VnwJM=", "aOs5gQqybtSwWNhNvhSwJ0jnOZoRpQ==", "XOs5twyzZcKBRA==", WebmConstants.MkvEbmlElement.CHANNELS);
        vpf.qam("SdkSettings.Prop", "", e);
        goto L11
    }

    public void qam(boolean r9) {
        Object r3 = this.sh;
        monitor-enter(r3);
    L9:
        th = move-exception;
        throw th;
    L5:
        if (this.xi == false) goto L12;
        if (r9 == true) goto L12;
        monitor-exit(r3);     // Catch: Throwable -> L9
        return;
    L12:
        if (xp.qam() == null) goto L53;
        this.dvi = false;     // Catch: Throwable -> L9
        File r10 = no();     // Catch: Throwable -> L9
        if (r10 != null) goto L16;
    L54:
        boolean r11 = this.xi;     // Catch: Throwable -> L9
        this.wc.countDown();     // Catch: Throwable -> L9
        this.xi = true;     // Catch: Throwable -> L9
        if (r11 == true) goto L59;
        qam r12 = this.nih;     // Catch: Throwable -> L9
        if (r12 == null) goto L59;
        r12.qam();     // Catch: Throwable -> L9
    L59:
        monitor-exit(r3);     // Catch: Throwable -> L9
        return;
    L16:
        if (r10.exists() == false) goto L54;
        Properties r4 = new Properties();     // Catch: Throwable -> L9
        FileInputStream r5 = null;
        FileInputStream r6 = new FileInputStream(r10);     // Catch: Throwable -> L31 OutOfMemoryError -> L33
        r4.load(r6);     // Catch: Throwable -> L24 OutOfMemoryError -> L26
        r4.size();     // Catch: Throwable -> L24 OutOfMemoryError -> L26
        new StringBuilder("items from ").append(r10.getAbsolutePath());     // Catch: Throwable -> L24 OutOfMemoryError -> L26
        if (r4.isEmpty() == true) goto L28;
        this.qgq = r4;     // Catch: Throwable -> L24 OutOfMemoryError -> L26
        this.lej.clear();     // Catch: Throwable -> L24 OutOfMemoryError -> L26
    L28:
        mug.qam(r6);     // Catch: Throwable -> L9
    L29:
        this.sh.notifyAll();     // Catch: Throwable -> L9
    L26:
        e = e;
        r5 = r6;
    L42:
        com.bytedance.sdk.openadsdk.gow.lej.qam(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V/SiBF7VnwJM=", "aOs5gQqybtSwWNhNvhSwJ0jnOZoRpQ==", "SeshmgK4", FacebookRequestErrorClassification.EC_INVALID_TOKEN);     // Catch: Throwable -> L40
        com.bytedance.sdk.component.utils.no.lej(r10);     // Catch: Throwable -> L45
    L47:
        if (r5 == null) goto L29;
        mug.qam(r5);     // Catch: Throwable -> L9
        goto L29
    L45:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V/SiBF7VnwJM=", "aOs5gQqybtSwWNhNvhSwJ0jnOZoRpQ==", "SeshmgK4", 193);     // Catch: Throwable -> L40
        vpf.qam("SdkSettings.Prop", "delete: ", th);     // Catch: Throwable -> L40
    L24:
        th = th;
        r5 = r6;
    L35:
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V/SiBF7VnwJM=", "aOs5gQqybtSwWNhNvhSwJ0jnOZoRpQ==", "SeshmgK4", 196);     // Catch: Throwable -> L40
        vpf.qam("SdkSettings.Prop", "reload: ", th);     // Catch: Throwable -> L40
        if (r5 == null) goto L29;
        mug.qam(r5);     // Catch: Throwable -> L9
        goto L29
    L40:
        th = move-exception;
        if (r5 == null) goto L51;
        mug.qam(r5);     // Catch: Throwable -> L9
    L51:
        this.sh.notifyAll();     // Catch: Throwable -> L9
        throw th;     // Catch: Throwable -> L9
    L33:
        e = e;
    L31:
        th = th;
        goto L35
    L53:
        this.dvi = true;     // Catch: Throwable -> L9
        goto L54
    }

    public <T> T qam(String r3, T r4, jdl.nf<T> r5) {
        if (r3 != null) goto L4;
    L17:
        return r4;
    L4:
        if (r3.isEmpty() == true) goto L17;
        T r6 = (T) this.lej.get(r3);
        if (r6 == null) goto L9;
        return r6;
    L9:
        wc();
        String r7 = this.qgq.getProperty(r3, null);
        if (r7 == null) goto L17;
        if (r5 == null) goto L17;
        T r8 = r5.nf(r7);
        if (r8 == null) goto L17;
        this.lej.put(r3, r8);
        return r8;
    }

    private void qam(Properties r7) {
        Object r3 = this.jdl;
        monitor-enter(r3);
    L10:
        th = move-exception;
        throw th;
    L5:
        FileOutputStream r4 = null;
        FileOutputStream r5 = new FileOutputStream(no());     // Catch: Throwable -> L16 Exception -> L18
        r7.store(r5, null);     // Catch: Throwable -> L12 Exception -> L14
        mug.qam(r5);     // Catch: Throwable -> L10
    L22:
        monitor-exit(r3);     // Catch: Throwable -> L10
        return;
    L14:
        e = e;
        r4 = r5;
    L19:
        com.bytedance.sdk.openadsdk.gow.lej.qam(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V/SiBF7VnwJM=", "aOs5gQqybtSwWNhNvhSwJ0jnOZoRpQ==", "SO87kDezRciDS9s=", 277);     // Catch: Throwable -> L16
        vpf.qam("SdkSettings.Prop", "saveToLocal: ", e);     // Catch: Throwable -> L16
        if (r4 == null) goto L22;
        mug.qam(r4);     // Catch: Throwable -> L10
    L12:
        th = th;
        r4 = r5;
    L24:
        if (r4 == null) goto L26;
        mug.qam(r4);     // Catch: Throwable -> L10
    L26:
        throw th;     // Catch: Throwable -> L10
    L18:
        e = e;
    L16:
        th = th;
        goto L24
    }
}
