package androidx.mediarouter.media;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class w0 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ MediaRouter.PrepareTransferNotifier f21923a;

    public /* synthetic */ w0(MediaRouter.PrepareTransferNotifier r3) {
        this.f21923a = r3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f21923a.finishTransfer();
    }
}
