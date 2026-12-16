package ads_mobile_sdk;

import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;

/* JADX INFO: loaded from: classes.dex */
public final class x50 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Mutex f18121a;

    public x50() {
        this.f18121a = MutexKt.b(false, 1, null);
    }
}
