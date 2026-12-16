package androidx.media3.effect;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class h2 implements VideoFrameProcessingTaskExecutor.Task {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ GlShaderProgram f20862a;

    public /* synthetic */ h2(GlShaderProgram r3) {
        this.f20862a = r3;
    }

    @Override // androidx.media3.effect.VideoFrameProcessingTaskExecutor.Task
    public final void run() {
        this.f20862a.signalEndOfCurrentInputStream();
    }
}
