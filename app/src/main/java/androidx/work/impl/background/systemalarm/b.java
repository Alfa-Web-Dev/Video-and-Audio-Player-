package androidx.work.impl.background.systemalarm;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class b implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ DelayMetCommandHandler f22096a;

    public /* synthetic */ b(DelayMetCommandHandler r3) {
        this.f22096a = r3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        DelayMetCommandHandler.b(this.f22096a);
    }
}
