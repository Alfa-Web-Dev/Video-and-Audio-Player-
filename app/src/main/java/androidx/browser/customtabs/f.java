package androidx.browser.customtabs;

import android.os.Handler;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class f implements Executor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Handler f20367a;

    public /* synthetic */ f(Handler r3) {
        this.f20367a = r3;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable r3) {
        this.f20367a.post(r3);
    }
}
