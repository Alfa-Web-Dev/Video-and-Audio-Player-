package androidx.media3.exoplayer;

import androidx.media3.common.util.HandlerWrapper;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class y2 implements Executor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ HandlerWrapper f21734a;

    public /* synthetic */ y2(HandlerWrapper r3) {
        this.f21734a = r3;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable r3) {
        this.f21734a.post(r3);
    }
}
