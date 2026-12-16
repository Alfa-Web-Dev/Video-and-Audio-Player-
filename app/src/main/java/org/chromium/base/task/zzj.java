package org.chromium.base.task;

import org.chromium.base.ThreadUtils;

/* JADX INFO: loaded from: classes7.dex */
public final class zzj extends TaskRunnerImpl implements zzf {
    public zzj(int r3) {
        super(r3, "UiThreadTaskRunner", 2);
    }

    @Override // org.chromium.base.task.TaskRunnerImpl
    protected final void f() {
        PostTask.d(this.f97649a);
        ThreadUtils.a().post(this.f97653e);
    }
}
