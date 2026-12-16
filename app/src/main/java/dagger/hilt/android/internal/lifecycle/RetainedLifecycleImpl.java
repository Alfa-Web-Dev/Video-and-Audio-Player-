package dagger.hilt.android.internal.lifecycle;

import dagger.hilt.android.ActivityRetainedLifecycle;
import dagger.hilt.android.ViewModelLifecycle;
import dagger.hilt.android.internal.ThreadUtil;
import dagger.hilt.android.lifecycle.RetainedLifecycle;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes6.dex */
public final class RetainedLifecycleImpl implements ActivityRetainedLifecycle, ViewModelLifecycle {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Set f81557a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f81558b;

    public RetainedLifecycleImpl() {
        this.f81557a = new HashSet();
        this.f81558b = false;
    }

    public void a() {
        ThreadUtil.a();
        this.f81558b = true;
        Iterator r3 = this.f81557a.iterator();
    L4:
        if (r3.hasNext() == false) goto L6;
        ((RetainedLifecycle.OnClearedListener) r3.next()).a();
        goto L4
    }
}
