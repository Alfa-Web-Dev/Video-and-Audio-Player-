package androidx.work.impl.background.systemalarm;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class a implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ DelayMetCommandHandler f22095a;

    public /* synthetic */ a(DelayMetCommandHandler r3) {
        this.f22095a = r3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        DelayMetCommandHandler.a(this.f22095a);
    }
}
