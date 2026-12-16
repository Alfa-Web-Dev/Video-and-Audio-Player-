package ads_mobile_sdk;

import com.google.android.gms.tasks.TaskCompletionSource;

/* JADX INFO: loaded from: classes.dex */
public final class jk3 extends ef3 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ TaskCompletionSource f7908b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ef3 f7909c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ pk3 f7910d;

    public jk3(pk3 r3, TaskCompletionSource r4, TaskCompletionSource r5, qy2 r6) {
        this.f7910d = r3;
        this.f7908b = r5;
        this.f7909c = r6;
        super(r4);
    }

    @Override // ads_mobile_sdk.ef3
    public final void a() {
        Object r3 = this.f7910d.f12435f;
        monitor-enter(r3);
        TaskCompletionSource r4 = this.f7908b;     // Catch: Throwable -> L7
        if (r4 == null) goto L10;
        this.f7910d.a(r4);     // Catch: Throwable -> L7
    L10:
        if (this.f7910d.f12441l.getAndIncrement() <= 0) goto L12;
        this.f7910d.f12431b.a("Already connected to the service.", new Object[0]);     // Catch: Throwable -> L7
    L12:
        this.f7910d.a(this.f7909c);     // Catch: Throwable -> L7
        monitor-exit(r3);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }
}
