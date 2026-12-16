package org.chromium.base.task;

import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes7.dex */
final class zzi extends WeakReference {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final long f97666a;

    zzi(TaskRunnerImpl r3) {
        super(r3, TaskRunnerImpl.b());
        this.f97666a = TaskRunnerImpl.a(r3);
    }
}
