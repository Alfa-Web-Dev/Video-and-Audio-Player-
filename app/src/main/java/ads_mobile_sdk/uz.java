package ads_mobile_sdk;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final class uz implements Executor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final uz f16388a = null;

    static {
        f16388a = new uz();
    }

    public uz() {
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable r3) {
        r3.run();
    }
}
