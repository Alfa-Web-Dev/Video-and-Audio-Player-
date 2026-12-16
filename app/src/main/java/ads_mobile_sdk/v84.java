package ads_mobile_sdk;

import android.app.AppOpsManager$OnOpActiveChangedListener;

/* JADX INFO: loaded from: classes.dex */
public final class v84 implements AppOpsManager$OnOpActiveChangedListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ w84 f16547a;

    public v84(w84 r3) {
        this.f16547a = r3;
    }

    public final void onOpActiveChanged(String r5, int r6, String r7, boolean r8) {
        w84 r9 = this.f16547a;
        monitor-enter(r9);
        if (r8 == false) goto L8;
        w84 r10 = this.f16547a;     // Catch: Throwable -> L6
        r10.f17469a.getClass();     // Catch: Throwable -> L6
        r10.f17472d = System.currentTimeMillis();     // Catch: Throwable -> L6
        this.f16547a.f17475g = true;     // Catch: Throwable -> L6
    L14:
        monitor-exit(r9);     // Catch: Throwable -> L6
        return;
    L8:
        this.f16547a.f17469a.getClass();     // Catch: Throwable -> L6
        long r11 = System.currentTimeMillis();     // Catch: Throwable -> L6
        w84 r12 = this.f16547a;     // Catch: Throwable -> L6
        long r3 = r12.f17473e;     // Catch: Throwable -> L6
        if (r3 > 0) goto L11;
    L13:
        r12.f17475g = false;     // Catch: Throwable -> L6
        goto L14
    L11:
        if (r11 < r3) goto L13;
        r12.f17474f = r11 - r3;     // Catch: Throwable -> L6
    L6:
        th = move-exception;
        throw th;
    }
}
