package androidx.javascriptengine.common;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ SequencedExecutor f20549a;

    public /* synthetic */ a(SequencedExecutor r3) {
        this.f20549a = r3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        SequencedExecutor.a(this.f20549a);
    }
}
