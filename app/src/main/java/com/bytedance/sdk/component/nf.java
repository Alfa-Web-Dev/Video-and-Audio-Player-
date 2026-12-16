package com.bytedance.sdk.component;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.HandlerThread;
import android.text.TextUtils;
import android.util.ArrayMap;
import android.util.Log;
import androidx.annotation.GuardedBy;
import androidx.annotation.RequiresApi;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.media3.muxer.WebmConstants;
import com.facebook.GraphResponse;
import com.vungle.ads.internal.protos.Sdk;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Properties;
import java.util.Set;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
public class nf {
    private static ArrayMap<File, nf> mug = null;
    private static boolean nf = false;

    @GuardedBy("TTPropHelper.class")
    private static ArrayMap<String, File> oe;
    protected static qam qam;
    private final File dvi;

    @GuardedBy("mLoadLock")
    private Properties jdl;
    private final Object lej;
    private final File nih;

    @GuardedBy("mLoadLock")
    private int no;

    @GuardedBy("this")
    private long qgq;
    private final Object sh;
    private volatile boolean wc;

    @GuardedBy("mWriteLock")
    private long xi;

    public class lej implements SharedPreferences.Editor {

        @GuardedBy("mEditorLock")
        private final Map<String, Object> lej;
        private final Object nf;
        final /* synthetic */ nf qam;

        @GuardedBy("mEditorLock")
        private boolean sh;

        public lej(nf r3) {
            this.qam = r3;
            this.nf = new Object();
            this.lej = new HashMap();
            this.sh = false;
        }

        private C0061nf nf() {
            Object r3 = nf.nf(this.qam);
            monitor-enter(r3);
        L7:
            th = move-exception;
            throw th;
        L5:
            if (nf.lej(this.qam) <= 0) goto L9;
            Properties r4 = new Properties();     // Catch: Throwable -> L7
            r4.putAll(nf.sh(this.qam));     // Catch: Throwable -> L7
            nf.qam(this.qam, r4);     // Catch: Throwable -> L7
        L9:
            Properties r5 = nf.sh(this.qam);     // Catch: Throwable -> L7
            nf.jdl(this.qam);     // Catch: Throwable -> L7
            Object r6 = this.nf;     // Catch: Throwable -> L7
            monitor-enter(r6);     // Catch: Throwable -> L7
            boolean r7 = false;
            if (this.sh == true) goto L14;
        L20:
            Iterator<Map.Entry<String, Object>> r8 = this.lej.entrySet().iterator();     // Catch: Throwable -> L16
        L22:
            if (r8.hasNext() == false) goto L38;
            Map.Entry<String, Object> r9 = r8.next();     // Catch: Throwable -> L16
            String r10 = r9.getKey();     // Catch: Throwable -> L16
            Object r11 = r9.getValue();     // Catch: Throwable -> L16
            if (r11 == this) goto L35;
            if (r11 == null) goto L35;
            if (r5.containsKey(r10) == false) goto L33;
            Object r12 = r5.get(r10);     // Catch: Throwable -> L16
            if (r12 == null) goto L33;
            if (r12.equals(String.valueOf(r11)) == true) goto L22;
        L33:
            r5.put(r10, String.valueOf(r11));     // Catch: Throwable -> L16
        L37:
            r7 = true;
        L35:
            if (r5.containsKey(r10) == false) goto L22;
            r5.remove(r10);     // Catch: Throwable -> L16
            goto L37
        L38:
            this.lej.clear();     // Catch: Throwable -> L16
            if (r7 == false) goto L41;
            nf.wc(this.qam);     // Catch: Throwable -> L16
        L41:
            long r13 = nf.no(this.qam);     // Catch: Throwable -> L16
            monitor-exit(r6);     // Catch: Throwable -> L16
            monitor-exit(r3);     // Catch: Throwable -> L7
            return new C0061nf(r13, r5, null);
        L14:
            if (r5.isEmpty() == true) goto L18;
            r5.clear();     // Catch: Throwable -> L16
            boolean r14 = true;
        L19:
            this.sh = false;     // Catch: Throwable -> L16
            r7 = r14;
            goto L20
        L18:
            r14 = false;
        L16:
            th = move-exception;
            throw th;     // Catch: Throwable -> L7
        }

        @Override // android.content.SharedPreferences.Editor
        public void apply() {
            C0061nf r3 = nf();
            nf.qam(this.qam, r3, false);
        }

        @Override // android.content.SharedPreferences.Editor
        public /* synthetic */ SharedPreferences.Editor clear() {
            return qam();
        }

        @Override // android.content.SharedPreferences.Editor
        public boolean commit() {
            if (nf.lej() == false) goto L5;
            long r4 = System.currentTimeMillis();
        L6:
            C0061nf r6 = nf();
            nf.qam(this.qam, r6, true);
            r6.lej.await();     // Catch: Throwable -> L13 InterruptedException -> L15
        L9:
            if (nf.lej() == false) goto L12;
            Log.d("TTPropHelper", nf.qam(this.qam).getName() + ":" + r6.qam + " committed after " + (System.currentTimeMillis() - r4) + " ms");
        L12:
            return r6.sh;
        L15:
            e = move-exception;
            com.bytedance.sdk.openadsdk.gow.lej.qam(e, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTD", "b9odhwysQcKMWtJPyCGyJ0vLKZwXs3s=", "WOEgmAqo", 403);     // Catch: Throwable -> L13
            if (nf.lej() == false) goto L29;
            Log.d("TTPropHelper", nf.qam(this.qam).getName() + ":" + r6.qam + " committed after " + (System.currentTimeMillis() - r4) + " ms");
            return false;
        L29:
            return false;
        L13:
            th = move-exception;
            if (nf.lej() == false) goto L25;
            Log.d("TTPropHelper", nf.qam(this.qam).getName() + ":" + r6.qam + " committed after " + (System.currentTimeMillis() - r4) + " ms");
        L25:
            throw th;
        L5:
            r4 = 0;
            goto L6
        }

        @Override // android.content.SharedPreferences.Editor
        public /* synthetic */ SharedPreferences.Editor putBoolean(String r3, boolean r4) {
            return qam(r3, r4);
        }

        @Override // android.content.SharedPreferences.Editor
        public /* synthetic */ SharedPreferences.Editor putFloat(String r3, float r4) {
            return qam(r3, r4);
        }

        @Override // android.content.SharedPreferences.Editor
        public /* synthetic */ SharedPreferences.Editor putInt(String r3, int r4) {
            return qam(r3, r4);
        }

        @Override // android.content.SharedPreferences.Editor
        public /* synthetic */ SharedPreferences.Editor putLong(String r3, long r4) {
            return qam(r3, r4);
        }

        @Override // android.content.SharedPreferences.Editor
        public /* synthetic */ SharedPreferences.Editor putString(String r3, String r4) {
            return qam(r3, r4);
        }

        @Override // android.content.SharedPreferences.Editor
        public /* synthetic */ SharedPreferences.Editor putStringSet(String r3, Set r4) {
            return qam(r3, r4);
        }

        public lej qam(String r4, Set<String> r5) {
            Object r3 = this.nf;
            monitor-enter(r3);
            Map<String, Object> r6 = this.lej;     // Catch: Throwable -> L11
            if (r5 != null) goto L7;
            HashSet r7 = null;
        L8:
            r6.put(r4, r7);     // Catch: Throwable -> L11
            monitor-exit(r3);     // Catch: Throwable -> L11
            return this;
        L7:
            r7 = new HashSet(r5);     // Catch: Throwable -> L11
        L11:
            th = move-exception;
            throw th;
        }

        @Override // android.content.SharedPreferences.Editor
        public /* synthetic */ SharedPreferences.Editor remove(String r3) {
            return qam(r3);
        }

        public lej qam(String r3, int r4) {
            Object r5 = this.nf;
            monitor-enter(r5);
            this.lej.put(r3, Integer.valueOf(r4));     // Catch: Throwable -> L7
            monitor-exit(r5);     // Catch: Throwable -> L7
            return this;
        L7:
            th = move-exception;
            throw th;
        }

        public lej qam(String r3, long r4) {
            Object r5 = this.nf;
            monitor-enter(r5);
            this.lej.put(r3, Long.valueOf(r4));     // Catch: Throwable -> L7
            monitor-exit(r5);     // Catch: Throwable -> L7
            return this;
        L7:
            th = move-exception;
            throw th;
        }

        public lej qam(String r3, float r4) {
            Object r5 = this.nf;
            monitor-enter(r5);
            this.lej.put(r3, Float.valueOf(r4));     // Catch: Throwable -> L7
            monitor-exit(r5);     // Catch: Throwable -> L7
            return this;
        L7:
            th = move-exception;
            throw th;
        }

        public lej qam(String r3, String r4) {
            Object r5 = this.nf;
            monitor-enter(r5);
            this.lej.put(r3, r4);     // Catch: Throwable -> L7
            monitor-exit(r5);     // Catch: Throwable -> L7
            return this;
        L7:
            th = move-exception;
            throw th;
        }

        public lej qam(String r3, boolean r4) {
            Object r5 = this.nf;
            monitor-enter(r5);
            this.lej.put(r3, Boolean.valueOf(r4));     // Catch: Throwable -> L7
            monitor-exit(r5);     // Catch: Throwable -> L7
            return this;
        L7:
            th = move-exception;
            throw th;
        }

        public lej qam(String r3) {
            Object r4 = this.nf;
            monitor-enter(r4);
            this.lej.put(r3, this);     // Catch: Throwable -> L7
            monitor-exit(r4);     // Catch: Throwable -> L7
            return this;
        L7:
            th = move-exception;
            throw th;
        }

        public lej qam() {
            Object r3 = this.nf;
            monitor-enter(r3);
            this.sh = true;     // Catch: Throwable -> L8
            monitor-exit(r3);     // Catch: Throwable -> L8
            return this;
        L8:
            th = move-exception;
            throw th;
        }
    }

    /* JADX INFO: renamed from: com.bytedance.sdk.component.nf$nf, reason: collision with other inner class name */
    private static class C0061nf {
        boolean jdl;
        final CountDownLatch lej;
        final Properties nf;
        final long qam;

        @GuardedBy("mWritingToDiskLock")
        volatile boolean sh;

        /* synthetic */ C0061nf(long r3, Properties r4, AnonymousClass1 r5) {
            this(r3, r4);
        }

        void qam(boolean r3, boolean r4) {
            this.jdl = r3;
            this.sh = r4;
            this.lej.countDown();
        }

        private C0061nf(long r3, Properties r5) {
            this.lej = new CountDownLatch(1);
            this.sh = false;
            this.jdl = false;
            this.qam = r3;
            this.nf = r5;
        }
    }

    public interface qam {
        HandlerThread qam(String r3, int r4);

        ExecutorService qam();
    }

    static {
    }

    private nf(File r3) {
        Object r4 = new Object();
        this.lej = r4;
        this.sh = new Object();
        this.jdl = new Properties();
        this.wc = false;
        this.no = 0;
        this.nih = r3;
        this.dvi = qam(r3);
        monitor-enter(r4);
        this.wc = false;     // Catch: Throwable -> L15
        monitor-exit(r4);     // Catch: Throwable -> L15
        qam r5 = qam;
        if (r5 != null) goto L9;
    L13:
        final String r6 = "TTPropHelper";
        new AnonymousClass1(this, r6).start();
        return;
    L9:
        if (r5.qam() == null) goto L13;
        qam.qam().execute(new AnonymousClass2(this));
        return;
    L15:
        th = move-exception;
        throw th;
    }

    static /* synthetic */ int jdl(nf r3) {
        int r4 = r3.no;
        r3.no = r4 + 1;
        return r4;
    }

    static /* synthetic */ int lej(nf r3) {
        return r3.no;
    }

    static /* synthetic */ Object nf(nf r3) {
        return r3.lej;
    }

    static /* synthetic */ long no(nf r3) {
        return r3.qgq;
    }

    static /* synthetic */ File qam(nf r3) {
        return r3.nih;
    }

    static /* synthetic */ Object qgq(nf r3) {
        return r3.sh;
    }

    static /* synthetic */ Properties sh(nf r3) {
        return r3.jdl;
    }

    static /* synthetic */ long wc(nf r4) {
        long r3 = r4.qgq;
        r4.qgq = 1 + r3;
        return r3;
    }

    static /* synthetic */ int xi(nf r3) {
        int r4 = r3.no;
        r3.no = r4 - 1;
        return r4;
    }

    static /* synthetic */ boolean lej() {
        return nf;
    }

    static /* synthetic */ void nf(nf r3, C0061nf r4, boolean r5) {
        r3.nf(r4, r5);
    }

    static /* synthetic */ Properties qam(nf r3, Properties r4) {
        r3.jdl = r4;
        return r4;
    }

    private void sh() {
    L3:
        if (this.wc == true) goto L8;
        this.lej.wait();     // Catch: InterruptedException -> L6
    L6:
        e = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(e, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTD", "b9odhwysQcKMWtJP", "WvksnBeQZsaET9NxgxKrLV8=", 196);
        goto L3
    }

    static /* synthetic */ void qam(nf r3, C0061nf r4, boolean r5) {
        r3.qam(r4, r5);
    }

    public lej nf() {
        return new lej(this);
    }

    @GuardedBy("mWriteLock")
    private void nf(C0061nf r21, boolean r22) {
        if (nf == false) goto L5;
        long r5 = System.currentTimeMillis();
    L6:
        boolean r3 = this.nih.exists();
        if (nf == false) goto L9;
        long r7 = System.currentTimeMillis();
        long r9 = r7;
    L10:
        if (r3 == true) goto L12;
    L117:
        Object r4 = this.sh;     // Catch: Throwable -> L80
        monitor-enter(r4);     // Catch: Throwable -> L80
        FileOutputStream r11 = null;
        FileOutputStream r13 = new FileOutputStream(this.nih);     // Catch: Throwable -> L66 Exception -> L68
    L49:
        e = e;
        r11 = r13;
    L51:
        long r16 = 0;
    L70:
        com.bytedance.sdk.openadsdk.gow.lej.qam(e, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTD", "b9odhwysQcKMWtJP", "TPwkgQaIZuGJRtI=", TypedValues.MotionType.TYPE_DRAW_PATH);     // Catch: Throwable -> L66
        Log.e("TTPropHelper", "saveToLocal: ", e);     // Catch: Throwable -> L66
        r21.qam(false, false);     // Catch: Throwable -> L66
        if (r11 != null) goto L119;
    L76:
        monitor-exit(r4);     // Catch: Throwable -> L64
        if (nf == false) goto L82;
        long r6 = System.currentTimeMillis();     // Catch: Throwable -> L80
    L83:
        this.dvi.delete();     // Catch: Throwable -> L80
        if (nf == false) goto L86;
        long r18 = System.currentTimeMillis();     // Catch: Throwable -> L80
    L87:
        this.xi = r21.qam;     // Catch: Throwable -> L80
        r21.qam(true, true);     // Catch: Throwable -> L80
        if (nf == false) goto L122;
        Log.d("TTPropHelper", "write: " + (r7 - r5) + "/" + (r9 - r5) + "/" + (r16 - r5) + "/" + (r6 - r5) + "/" + (r18 - r5));     // Catch: Throwable -> L80
        return;
    L122:
        return;
    L86:
        r18 = 0;
        goto L87
    L82:
        r6 = 0;
        goto L83
    L119:
        r11.close();     // Catch: Throwable -> L74
    L74:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTD", "b9odhwysQcKMWtJP", "TPwkgQaIZuGJRtI=", 615);     // Catch: Throwable -> L64
        Log.w("TTPropHelper", th.getMessage());     // Catch: Throwable -> L64
    L47:
        th = move-exception;
        Throwable r8 = th;
        r11 = r13;
    L91:
        if (r11 == null) goto L123;
        r11.close();     // Catch: Throwable -> L94
    L124:
        throw r8;     // Catch: Throwable -> L64
    L94:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTD", "b9odhwysQcKMWtJP", "TPwkgQaIZuGJRtI=", 615);     // Catch: Throwable -> L64
        Log.w("TTPropHelper", th.getMessage());     // Catch: Throwable -> L64
        throw r8;     // Catch: Throwable -> L64
    L123:
        throw r8;     // Catch: Throwable -> L64
    L44:
        if (nf == false) goto L52;
        r16 = System.currentTimeMillis();     // Catch: Throwable -> L47 Exception -> L49
    L108:
        r21.nf.store(r13, null);     // Catch: Throwable -> L47 Exception -> L57
        if (nf == false) goto L114;
        Log.d("TTPropHelper", "save: " + r21.nf);     // Catch: Throwable -> L47 Exception -> L57
        Log.d("TTPropHelper", "saveToLocal: save to" + this.nih.getAbsolutePath() + GraphResponse.SUCCESS_KEY);     // Catch: Throwable -> L47 Exception -> L57
    L114:
        r13.close();     // Catch: Throwable -> L61
    L61:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTD", "b9odhwysQcKMWtJP", "TPwkgQaIZuGJRtI=", 615);     // Catch: Throwable -> L64
        Log.w("TTPropHelper", th.getMessage());     // Catch: Throwable -> L64
    L57:
        e = e;
        r11 = r13;
        goto L70
    L52:
        r16 = 0;
    L64:
        th = move-exception;
        throw th;     // Catch: Throwable -> L80
    L66:
        th = move-exception;
        r8 = th;
    L68:
        e = e;
    L80:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTD", "b9odhwysQcKMWtJP", "TPwkgQaIZuGJRtI=", 646);
        Log.w("TTPropHelper", "writeToFile: Got exception:", th);
        if (this.nih.exists() == true) goto L102;
    L104:
        r21.qam(false, false);
        return;
    L102:
        if (this.nih.delete() == true) goto L104;
        Log.e("TTPropHelper", "Couldn't clean up partially-written file " + this.nih);
        goto L104
    L12:
        if (this.xi >= r21.qam) goto L26;
        if (r22 == false) goto L15;
        boolean r10 = true;
    L27:
        if (r10 == true) goto L30;
        r21.qam(false, true);
        return;
    L30:
        boolean r12 = this.dvi.exists();
        if (nf == false) goto L33;
        r9 = System.currentTimeMillis();
    L33:
        if (r12 == false) goto L35;
        this.nih.delete();
        goto L117
    L35:
        if (this.nih.renameTo(this.dvi) == true) goto L117;
        Log.e("TTPropHelper", "Couldn't rename file " + this.nih + " to backup file " + this.dvi);
        r21.qam(false, false);
        return;
    L15:
        Object r14 = this.lej;
        monitor-enter(r14);
    L23:
        th = move-exception;
        throw th;
    L18:
        if (this.qgq != r21.qam) goto L20;
        r10 = true;
    L21:
        monitor-exit(r14);     // Catch: Throwable -> L23
        goto L27
    L20:
        r10 = false;
        goto L21
    L26:
        r10 = false;
        goto L27
    L9:
        r7 = 0;
        r9 = 0;
        goto L10
    L5:
        r5 = 0;
        goto L6
    }

    public static void qam(@NotNull qam r3) {
        qam = r3;
    }

    @RequiresApi(api = 19)
    public static nf qam(@NotNull Context r3, String r4) {
        if (TextUtils.isEmpty(r4) == false) goto L6;
        r4 = "tt_prop";
    L6:
        monitor-enter(nf.class);
    L10:
        th = move-exception;
        throw th;
    L8:
        if (oe != null) goto L12;
        oe = new ArrayMap();     // Catch: Throwable -> L10
    L12:
        File r5 = oe.get(r4);     // Catch: Throwable -> L10
        if (r5 != null) goto L16;
        r5 = new File(r3.getFilesDir(), r4);     // Catch: Throwable -> L10
        oe.put(r4, r5);     // Catch: Throwable -> L10
    L16:
        if (mug != null) goto L18;
        mug = new ArrayMap();     // Catch: Throwable -> L10
    L18:
        nf r6 = mug.get(r5);     // Catch: Throwable -> L10
        if (r6 != null) goto L23;
        nf r7 = new nf(r5);     // Catch: Throwable -> L10
        mug.put(r5, r7);     // Catch: Throwable -> L10
        monitor-exit(nf.class);     // Catch: Throwable -> L10
        return r7;
    L23:
        monitor-exit(nf.class);
        return r6;
    }

    static File qam(File r3) {
        return new File(r3.getPath() + ".bak");
    }

    public void qam() {
        Object r3 = this.lej;
        monitor-enter(r3);
    L9:
        th = move-exception;
        throw th;
    L5:
        if (this.wc == false) goto L14;
        if (nf == false) goto L11;
        Log.d("TTPropHelper", "reload: already loaded, ignore");     // Catch: Throwable -> L9
    L11:
        monitor-exit(r3);     // Catch: Throwable -> L9
        return;
    L14:
        if (this.dvi.exists() == false) goto L16;
        this.nih.delete();     // Catch: Throwable -> L9
        this.dvi.renameTo(this.nih);     // Catch: Throwable -> L9
    L16:
        monitor-exit(r3);     // Catch: Throwable -> L9
        if (nf == false) goto L20;
        Log.d("TTPropHelper", "reload: " + this.nih.getAbsolutePath() + ", exist? " + this.nih.exists());
    L20:
        Properties r4 = null;
        if (this.nih.exists() == false) goto L47;
        Properties r5 = new Properties();
        FileInputStream r6 = new FileInputStream(this.nih);     // Catch: Throwable -> L34
        r5.load(r6);     // Catch: Throwable -> L28
        if (nf == false) goto L64;
        Log.d("TTPropHelper", "reload: find " + r5.size() + " ,items from " + this.nih.getAbsolutePath());     // Catch: Throwable -> L28
    L64:
        r6.close();     // Catch: Throwable -> L32
    L39:
        r4 = r5;
    L32:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTD", "b9odhwysQcKMWtJP", "V+EskSWuZsqkQ8RW", 177);
        Log.w("TTPropHelper", th.getMessage());
    L28:
        Throwable th = th;
    L62:
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTD", "b9odhwysQcKMWtJP", "V+EskSWuZsqkQ8RW", WebmConstants.MkvEbmlElement.PREV_SIZE);     // Catch: Throwable -> L40
        Log.e("TTPropHelper", "reload: ", th);     // Catch: Throwable -> L40
        if (r6 == null) goto L39;
    L40:
        th = move-exception;
        if (r6 != null) goto L69;
    L46:
        throw th;
    L69:
        r6.close();     // Catch: Throwable -> L44
    L44:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTD", "b9odhwysQcKMWtJP", "V+EskSWuZsqkQ8RW", 177);
        Log.w("TTPropHelper", th.getMessage());
    L34:
        th = move-exception;
        r6 = null;
        th = th;
    L47:
        Object r7 = this.lej;
        monitor-enter(r7);
        if (r4 != null) goto L71;
    L55:
        this.wc = true;     // Catch: Throwable -> L53
        this.lej.notifyAll();     // Catch: Throwable -> L53
        monitor-exit(r7);     // Catch: Throwable -> L53
        return;
    L53:
        th = move-exception;
        throw th;
    L71:
        if (r4.isEmpty() == true) goto L55;
        this.jdl = r4;     // Catch: Throwable -> L53
        goto L55
    }

    public String qam(String r3, String r4) {
        if (TextUtils.isEmpty(r3) == false) goto L5;
        return r4;
    L5:
        Object r5 = this.lej;
        monitor-enter(r5);
        sh();     // Catch: Throwable -> L10
        String r6 = this.jdl.getProperty(r3, r4);     // Catch: Throwable -> L10
        monitor-exit(r5);     // Catch: Throwable -> L10
        return r6;
    L10:
        th = move-exception;
        throw th;
    }

    public int qam(String r6, int r7) {
        if (TextUtils.isEmpty(r6) == true) goto L15;
        Object r3 = this.lej;
        monitor-enter(r3);
        sh();     // Catch: Throwable -> L10 NumberFormatException -> L12
        int r8 = Integer.parseInt(this.jdl.getProperty(r6, String.valueOf(r7)));     // Catch: Throwable -> L10 NumberFormatException -> L12
        monitor-exit(r3);     // Catch: Throwable -> L10
        return r8;
    L12:
        e = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(e, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTD", "b9odhwysQcKMWtJP", "XOs5vA2o", Sdk.SDKError.Reason.AD_RESPONSE_RETRY_AFTER_VALUE);     // Catch: Throwable -> L10
        Log.e("TTPropHelper", e.getMessage());     // Catch: Throwable -> L10
    L10:
        th = move-exception;
        throw th;
    L15:
        return r7;
    }

    public long qam(String r6, long r7) {
        if (TextUtils.isEmpty(r6) == true) goto L15;
        Object r3 = this.lej;
        monitor-enter(r3);
        sh();     // Catch: Throwable -> L10 NumberFormatException -> L12
        long r8 = Long.parseLong(this.jdl.getProperty(r6, String.valueOf(r7)));     // Catch: Throwable -> L10 NumberFormatException -> L12
        monitor-exit(r3);     // Catch: Throwable -> L10
        return r8;
    L12:
        e = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(e, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTD", "b9odhwysQcKMWtJP", "XOs5uQyybg==", WebmConstants.MkvEbmlElement.VOID);     // Catch: Throwable -> L10
        Log.e("TTPropHelper", e.getMessage());     // Catch: Throwable -> L10
    L10:
        th = move-exception;
        throw th;
    L15:
        return r7;
    }

    public boolean qam(String r6, boolean r7) {
        if (TextUtils.isEmpty(r6) == true) goto L15;
        Object r3 = this.lej;
        monitor-enter(r3);
        sh();     // Catch: Throwable -> L10 NumberFormatException -> L12
        boolean r8 = Boolean.parseBoolean(this.jdl.getProperty(r6, String.valueOf(r7)));     // Catch: Throwable -> L10 NumberFormatException -> L12
        monitor-exit(r3);     // Catch: Throwable -> L10
        return r8;
    L12:
        e = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(e, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTD", "b9odhwysQcKMWtJP", "XOs5twyzZcKBRA==", 267);     // Catch: Throwable -> L10
        Log.e("TTPropHelper", e.getMessage());     // Catch: Throwable -> L10
    L10:
        th = move-exception;
        throw th;
    L15:
        return r7;
    }

    private void qam(final C0061nf r4, final boolean r5) {
        Runnable r3 = new AnonymousClass3(this, r4, r5);
        if (r5 == false) goto L17;
        Object r6 = this.lej;
        monitor-enter(r6);
    L14:
        th = move-exception;
        throw th;
    L7:
        if (this.no != 1) goto L9;
        boolean r7 = true;
    L10:
        monitor-exit(r6);     // Catch: Throwable -> L14
        if (r7 == false) goto L17;
        r3.run();
        return;
    L9:
        r7 = false;
    L17:
        com.bytedance.sdk.component.lej.qam(r3, true ^ r5);
    }
}
