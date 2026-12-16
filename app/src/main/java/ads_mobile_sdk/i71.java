package ads_mobile_sdk;

import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
public final class i71 implements h71 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static i71 f6834b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final j71 f6835a;

    public i71(Context r3) {
        this.f6835a = j71.a(r3);
    }

    public final boolean a() {
        monitor-enter(i71.class);
        boolean r3 = this.f6835a.f7592b.getBoolean("paidv2_publisher_option", true);     // Catch: Throwable -> L7
        monitor-exit(i71.class);     // Catch: Throwable -> L7
        return r3;
    L7:
        th = move-exception;
        throw th;
    }

    public final boolean b() {
        monitor-enter(i71.class);
        boolean r3 = this.f6835a.f7592b.getBoolean("paidv2_user_option", true);     // Catch: Throwable -> L7
        monitor-exit(i71.class);     // Catch: Throwable -> L7
        return r3;
    L7:
        th = move-exception;
        throw th;
    }

    public static final i71 a(Context r3) {
        monitor-enter(i71.class);
    L7:
        th = move-exception;
        throw th;
    L5:
        if (f6834b != null) goto L9;
        f6834b = new i71(r3);     // Catch: Throwable -> L7
    L9:
        i71 r4 = f6834b;     // Catch: Throwable -> L7
        monitor-exit(i71.class);     // Catch: Throwable -> L7
        return r4;
    }
}
