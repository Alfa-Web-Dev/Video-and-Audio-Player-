package com.bytedance.sdk.openadsdk.core.dvi.qam;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.os.Process;
import android.util.ArrayMap;
import androidx.core.app.NotificationCompat;
import com.bytedance.sdk.component.utils.jgs;
import com.bytedance.sdk.openadsdk.core.xp;
import com.bytedance.sdk.openadsdk.gow.lej;
import com.vungle.ads.internal.protos.Sdk;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class nf {
    private static volatile nf qam;
    private boolean dvi;
    private long jdl;
    private final AtomicBoolean lej;
    private final ArrayList<String> nf;
    private boolean nih;
    private String no;
    private String qgq;
    private long sh;
    private long wc;
    private String xi;

    static {
    }

    public nf() {
        this.nf = new ArrayList();
        this.lej = new AtomicBoolean(false);
        this.sh = System.currentTimeMillis();
        this.jdl = 0;
        this.wc = 0;
        this.no = "";
        this.qgq = "";
        this.xi = "";
        this.nih = false;
        this.dvi = false;
    }

    public static nf qam(Application r3) {
        if (qam != null) goto L20;
        monitor-enter(nf.class);
    L13:
        th = move-exception;
        throw th;
    L7:
        if (qam != null) goto L15;
        nf r4 = new nf();     // Catch: Throwable -> L13
        qam = r4;     // Catch: Throwable -> L13
        r4.nih = qam(r3);     // Catch: Throwable -> L13
        nf r5 = qam;     // Catch: Throwable -> L13
        if (qam(r3.getApplicationContext(), "android.permission.SYSTEM_ALERT_WINDOW") != 0) goto L11;
        boolean r6 = true;
    L12:
        r5.dvi = r6;     // Catch: Throwable -> L13
        qam.qam();     // Catch: Throwable -> L13
        goto L15
    L11:
        r6 = false;
    L15:
        monitor-exit(nf.class);     // Catch: Throwable -> L13
    L20:
        return qam;
    }

    public void nf(Activity r3) {
        String r4 = r3.getLocalClassName();
        if (this.nf.contains(r4) == false) goto L6;
        this.nf.remove(r4);
    L6:
        if (this.nf.size() != 0) goto L9;
        this.sh = System.currentTimeMillis();
        this.lej.set(true);
        this.qgq = r4;
        return;
    }

    private static int qam(Context r3, String r4) {
        return r3.checkPermission(r4, Process.myPid(), Process.myUid());
    L4:
        th = move-exception;
        lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V/SiWTaxoyYdG0lyeHK86", "euoenQyrSs+FSdx7gwOTLVg=", "WOYolgiPbMuGetJPgRizO1LhIw==", 68);
        return -1;
    }

    private static boolean qam(Context r3) {
        if (r3 != null) goto L5;
        return false;
    L5:
        ApplicationInfo r4 = r3.getApplicationInfo();
        if (r4 != null) goto L8;
    L10:
        return false;
    L8:
        if ((r4.flags & 1) <= 0) goto L10;
        return true;
    }

    public void qam(Activity r5) {
        String r6 = r5.getLocalClassName();
        if (this.nf.size() != 0) goto L6;
        this.no = r6;
        this.jdl = System.currentTimeMillis();
        this.wc = System.currentTimeMillis() - this.sh;
        this.lej.set(false);
    L6:
        if (this.nf.contains(r6) == true) goto L9;
        this.nf.add(r6);
    L9:
        if (r6.contains("com.bytedance.sdk.openadsdk.activity.TTFullScreenExpressVideoActivity") == false) goto L11;
        return;
    L11:
        if (r6.contains("com.bytedance.sdk.openadsdk.activity.TTRewardExpressVideoActivity") == true) goto L15;
        this.xi = r6;
        return;
    }

    private void qam() {
        Class<?> r3 = Class.forName("android.app.ActivityThread");     // Catch: Throwable -> L14
        Method r4 = r3.getDeclaredMethod("currentActivityThread", null);     // Catch: Throwable -> L14
        boolean r5 = true;
        r4.setAccessible(true);     // Catch: Throwable -> L14
        Object r6 = r4.invoke(null, null);     // Catch: Throwable -> L14
        Field r7 = r3.getDeclaredField("mActivities");     // Catch: Throwable -> L14
        r7.setAccessible(true);     // Catch: Throwable -> L14
        ArrayMap r8 = (ArrayMap) r7.get(r6);     // Catch: Throwable -> L14
        if (r8 == null) goto L31;
        int r9 = r8.size();     // Catch: Throwable -> L14
        if (r9 <= 0) goto L32;
        Class<?> r10 = Class.forName("android.app.ActivityThread$ActivityClientRecord");     // Catch: Throwable -> L14
        Field r11 = r10.getDeclaredField("stopped");     // Catch: Throwable -> L14
        r11.setAccessible(true);     // Catch: Throwable -> L14
        Field r12 = r10.getDeclaredField("activity");     // Catch: Throwable -> L14
        r12.setAccessible(true);     // Catch: Throwable -> L14
        int r13 = 0;
    L8:
        if (r13 >= r9) goto L17;
        Object r14 = r8.valueAt(r13);     // Catch: Throwable -> L14
        if (((Boolean) r11.get(r14)).booleanValue() == true) goto L16;
        String r15 = ((Activity) r12.get(r14)).getLocalClassName();     // Catch: Throwable -> L14
        if (this.nf.contains(r15) == true) goto L16;
        this.nf.add(r15);     // Catch: Throwable -> L14
    L16:
        r13 = r13 + 1;     // Catch: Throwable -> L14
        goto L8
    L17:
        AtomicBoolean r16 = this.lej;     // Catch: Throwable -> L14
        if (this.nf.size() <= 0) goto L21;
        r5 = false;
    L21:
        r16.set(r5);     // Catch: Throwable -> L14
        return;
    L32:
        return;
    L31:
        return;
    L14:
        th = move-exception;
        lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V/SiWTaxoyYdG0lyeHK86", "euoenQyrSs+FSdx7gwOTLVg=", "UuAkgSK/fc6WQ8NEpR+mJw==", 162);
    }

    public String qam(String r10, long r11, int r13) {
        long r3 = System.currentTimeMillis();
        long r4 = r3 - this.jdl;
        long r5 = r3 - r11;
        if (r5 >= 500) goto L5;
        int r12 = 1;
    L7:
        if (this.lej.get() == false) goto L12;
        if (this.dvi == false) goto L12;
        r12 = r12 | 2;
    L12:
        if (this.lej.get() == false) goto L14;
    L27:
        String r14 = new JSONObject().put("rst", r12).put("adtag", r10).put("bakdur", this.wc).put("rit", r13).put("poptime", r4).put("unlocktime", r5).put("bakground", this.lej).put("alert", this.dvi).put(NotificationCompat.CATEGORY_SYSTEM, this.nih).put("actsize", this.nf.size()).put("mutiproc", true ^ jgs.qam(xp.qam())).toString();     // Catch: JSONException -> L23
    L25:
        this.no = "";
        this.wc = 0;
        this.jdl = 0;
        this.sh = System.currentTimeMillis();
        return r14;
    L23:
        e = move-exception;
        lej.qam(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V/SiWTaxoyYdG0lyeHK86", "euoenQyrSs+FSdx7gwOTLVg=", "XOs5twK/YuaEed9SmzKoLVjlH5AQqWXT", Sdk.SDKError.Reason.INVALID_GZIP_BID_PAYLOAD_VALUE);
        r14 = "";
        goto L25
    L14:
        if (this.wc < 5000) goto L27;
        if (r4 >= 1000) goto L27;
        if (this.qgq.equals(this.xi) == false) goto L20;
        r12 = r12 | 4;
        goto L27
    L20:
        r12 = r12 | 8;
        goto L27
    L5:
        r12 = 0;
        goto L7
    }
}
