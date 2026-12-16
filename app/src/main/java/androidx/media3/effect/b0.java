package androidx.media3.effect;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class b0 implements VideoFrameProcessingTaskExecutor.Task {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ DefaultVideoCompositor f20807a;

    public /* synthetic */ b0(DefaultVideoCompositor r3) {
        this.f20807a = r3;
    }

    @Override // androidx.media3.effect.VideoFrameProcessingTaskExecutor.Task
    public final void run() {
        DefaultVideoCompositor.d(this.f20807a);
    }
}
