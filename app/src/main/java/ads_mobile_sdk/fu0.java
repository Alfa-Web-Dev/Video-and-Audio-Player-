package ads_mobile_sdk;

import android.content.Context;
import android.os.Build;

/* JADX INFO: loaded from: classes.dex */
public final class fu0 implements dy1 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static volatile fu0 f5139d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile Boolean f5140a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile Boolean f5141b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Context f5142c;

    public fu0(Context r3) {
        this.f5142c = r3;
        a();
    }

    public final boolean a() {
        if (this.f5140a != null) goto L5;
        monitor-enter(this);
    L12:
        th = move-exception;
        throw th;
    L8:
        if (this.f5140a == null) goto L15;
        boolean r3 = this.f5140a.booleanValue();     // Catch: Throwable -> L12
        monitor-exit(this);     // Catch: Throwable -> L12
        return r3;
    L15:
        if (this.f5142c != null) goto L17;
    L25:
        boolean r4 = false;
    L26:
        this.f5140a = Boolean.valueOf(r4);     // Catch: Throwable -> L12
        monitor-exit(this);     // Catch: Throwable -> L12
        return r4;
    L17:
        if (Build.MANUFACTURER.equalsIgnoreCase("Amazon") == false) goto L25;
        if (Build.MODEL.toLowerCase().startsWith("aft") == false) goto L25;
        int r5 = Build.VERSION.SDK_INT;     // Catch: Throwable -> L12
        if (r5 < 25) goto L25;
        if (r5 > 30) goto L25;
        r4 = true;
        goto L26
    L5:
        return this.f5140a.booleanValue();
    }

    public static fu0 a(Context r3) {
        if (f5139d != null) goto L16;
        monitor-enter(fu0.class);
    L9:
        th = move-exception;
        throw th;
    L7:
        if (f5139d != null) goto L11;
        f5139d = new fu0(r3);     // Catch: Throwable -> L9
    L11:
        monitor-exit(fu0.class);     // Catch: Throwable -> L9
    L16:
        return f5139d;
    }
}
