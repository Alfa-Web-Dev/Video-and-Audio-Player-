package ads_mobile_sdk;

import android.content.Context;
import android.graphics.Rect;
import android.os.Build;
import android.os.SystemClock;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public final class t14 implements j34 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f15008a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f15009b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f15010c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f15011d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f15012e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f15013f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f15014g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f15015h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final zy f15016i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final long f15017j;

    public t14(zy r3) {
        this.f15008a = -1;
        this.f15009b = -1;
        this.f15010c = -1;
        this.f15011d = -1;
        this.f15012e = -1;
        this.f15013f = -1;
        this.f15014g = -1;
        this.f15015h = -1;
        this.f15016i = r3;
        this.f15017j = a();
    }

    @Override // ads_mobile_sdk.j34
    public final synchronized void a(HashMap r3) {
        monitor-enter(this);
        this.f15009b = this.f15008a;     // Catch: Throwable -> L6
        this.f15008a = a();     // Catch: Throwable -> L6
        c(r3);     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    @Override // ads_mobile_sdk.j34
    public final synchronized void b(HashMap r3) {
        monitor-enter(this);
        this.f15015h = this.f15014g;     // Catch: Throwable -> L6
        this.f15014g = a();     // Catch: Throwable -> L6
        c(r3);     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    public final void c(HashMap r3) {
        r3.put("tcq", Long.valueOf(this.f15008a));
        r3.put("tpq", Long.valueOf(this.f15009b));
        r3.put("tcc", Long.valueOf(this.f15014g));
        r3.put("tpc", Long.valueOf(this.f15015h));
        r3.put("tpv", Long.valueOf(this.f15011d));
        r3.put("tcv", Long.valueOf(this.f15010c));
        r3.put("tchv", Long.valueOf(this.f15012e));
        r3.put("tphv", Long.valueOf(this.f15013f));
        r3.put("tst", Long.valueOf(this.f15017j));
    }

    public static View b(View r3) {
        if (r3.getClass().getName().contains("DebugGestureViewWrapper") == true) goto L5;
        return r3;
    L5:
        return ((ViewGroup) r3).getChildAt(0);
    }

    @Override // ads_mobile_sdk.j34
    public final synchronized void a(HashMap r6, Context r7, View r8) {
        monitor-enter(this);
        this.f15011d = this.f15010c;     // Catch: Throwable -> L6
        this.f15010c = a();     // Catch: Throwable -> L6
        long r3 = this.f15012e;     // Catch: Throwable -> L6
        if (r3 == (-1)) goto L9;
        this.f15013f = r3;     // Catch: Throwable -> L6
    L9:
        if (Build.VERSION.SDK_INT >= 33) goto L11;
    L13:
        WindowManager r9 = (WindowManager) r7.getSystemService("window");     // Catch: Throwable -> L6
        if (r9 != null) goto L16;
    L15:
        DisplayMetrics r10 = null;
    L21:
        if (r10 == null) goto L43;
        int r4 = r10.widthPixels * r10.heightPixels;     // Catch: Throwable -> L6
        if (r8 == null) goto L43;
        if (r8.getVisibility() != 0) goto L43;
        if (r8.getAlpha() <= 0.0f) goto L43;
        if (r8.isShown() == true) goto L34;
    L36:
        int r5 = Math.min(r8.getWidth(), r10.widthPixels);     // Catch: Throwable -> L6
        int r11 = Math.min(r8.getHeight(), r10.heightPixels) * r5;     // Catch: Throwable -> L6
        if ((r11 * 2) >= r4) goto L42;
        if (r11 != 0) goto L43;
        if (a(r8) == false) goto L43;
    L42:
        this.f15012e = this.f15010c;     // Catch: Throwable -> L6
    L44:
        c(r6);     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L34:
        if (r8.getGlobalVisibleRect(new Rect()) == true) goto L36;
    L43:
        this.f15012e = -1;     // Catch: Throwable -> L6
        goto L44
    L16:
        Display r12 = r9.getDefaultDisplay();     // Catch: Throwable -> L6
        DisplayMetrics r13 = new DisplayMetrics();     // Catch: Throwable -> L6
        r12.getRealMetrics(r13);     // Catch: Throwable -> L6 NoSuchMethodError -> L19
    L20:
        r10 = r13;
        goto L21
    L19:
        r12.getMetrics(r13);     // Catch: Throwable -> L6
        goto L20
    L11:
        if (gm4.a(r7) == true) goto L13;
    L6:
        th = move-exception;
        throw th;
    }

    public final long a() {
        this.f15016i.getClass();
        return SystemClock.uptimeMillis();
    }

    public static boolean a(View r5) {
        View r6 = b(r5);     // Catch: Throwable -> L13
        Object r7 = r6.getClass().getMethod("getAdConfiguration", null).invoke(r6, null);     // Catch: Throwable -> L13
        Integer r3 = (Integer) r7.getClass().getField("adType").get(r7);     // Catch: Throwable -> L13
        r3.getClass();     // Catch: Throwable -> L13
        String r8 = (String) r7.getClass().getMethod("adTypeToString", new Class[]{Integer.TYPE}).invoke(null, new Object[]{r3});     // Catch: Throwable -> L13
        if (r8.contains("INTERSTITIAL") == false) goto L6;
        return true;
    L6:
        if (r8.contains("APP_OPEN") == true) goto L16;
        if (r8.contains("REWARDED") == true) goto L17;
        return false;
    L17:
        return true;
    L16:
        return true;
    L13:
        return false;
    }
}
