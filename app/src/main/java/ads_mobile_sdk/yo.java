package ads_mobile_sdk;

import android.content.Context;
import android.util.Log;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class yo {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final HashMap f19232d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static volatile yo f19233e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final zo f19234a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Context f19235b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public volatile ArrayList f19236c;

    static {
        f19232d = new HashMap();
    }

    public yo(Context r3) {
        this.f19234a = new zo();
        if (r3 == null) goto L5;
        Context r4 = r3.getApplicationContext();
    L6:
        this.f19235b = r4;
        b();
        return;
    L5:
        r4 = null;
        goto L6
    }

    public final List a() {
        if (this.f19236c != null) goto L5;
        monitor-enter(this);
    L12:
        th = move-exception;
        throw th;
    L8:
        if (this.f19236c == null) goto L33;
        ArrayList r3 = this.f19236c;     // Catch: Throwable -> L12
        monitor-exit(this);     // Catch: Throwable -> L12
        return r3;
    L33:
        ArrayList r4 = new ArrayList();     // Catch: Throwable -> L12 Exception -> L22
        Iterator r5 = f19232d.entrySet().iterator();     // Catch: Throwable -> L12 Exception -> L22
    L16:
        if (r5.hasNext() == false) goto L24;
        Map.Entry r6 = (Map.Entry) r5.next();     // Catch: Throwable -> L12 Exception -> L22
        if (((fu0) ((dy1) r6.getValue())).a() == false) goto L16;
        zo r7 = this.f19234a;     // Catch: Throwable -> L12 Exception -> L22
        String r8 = (String) r6.getKey();     // Catch: Throwable -> L12 Exception -> L22
        Context r9 = this.f19235b;     // Catch: Throwable -> L12 Exception -> L22
        r7.getClass();     // Catch: Throwable -> L12 Exception -> L22
        eu0 r10 = zo.a(r9, r8);     // Catch: Throwable -> L12 Exception -> L22
        if (r10 == null) goto L16;
        r4.add(r10);     // Catch: Throwable -> L12 Exception -> L22
        goto L16
    L24:
        this.f19236c = r4;     // Catch: Throwable -> L12 Exception -> L22
        ArrayList r11 = this.f19236c;     // Catch: Throwable -> L12 Exception -> L22
        monitor-exit(this);     // Catch: Throwable -> L12
        return r11;
    L22:
        e = move-exception;
        Log.e("OMIDLIB", "Error getting supported attestation mechanisms", e);     // Catch: Throwable -> L12
        this.f19236c = new ArrayList();     // Catch: Throwable -> L12
        return this.f19236c;
    L5:
        return this.f19236c;
    }

    public final void b() {
        f19232d.put("FireTVFOSDAT", fu0.a(this.f19235b));
    }

    public static yo a(Context r3) {
        if (f19233e != null) goto L16;
        monitor-enter(yo.class);
    L9:
        th = move-exception;
        throw th;
    L7:
        if (f19233e != null) goto L11;
        f19233e = new yo(r3);     // Catch: Throwable -> L9
    L11:
        monitor-exit(yo.class);     // Catch: Throwable -> L9
    L16:
        return f19233e;
    }
}
