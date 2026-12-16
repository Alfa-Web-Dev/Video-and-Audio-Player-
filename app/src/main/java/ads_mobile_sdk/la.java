package ads_mobile_sdk;

import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;

/* JADX INFO: loaded from: classes.dex */
public final class la extends ka {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final cx1 f9243a;

    public la(cx1 r3) {
        new TaskCompletionSource().getTask();
        this.f9243a = r3;
    }

    @Override // ads_mobile_sdk.ka
    public final Task a(int r8, long r9, Exception r11) {
        ((ex1) this.f9243a).a(r8, r9, r11, null);
        TaskCompletionSource r10 = new TaskCompletionSource();
        r10.setResult(Boolean.TRUE);
        return r10.getTask();
    }
}
