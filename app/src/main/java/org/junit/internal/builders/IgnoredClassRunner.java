package org.junit.internal.builders;

import org.junit.runner.Description;
import org.junit.runner.Runner;
import org.junit.runner.notification.RunNotifier;

/* JADX INFO: loaded from: classes7.dex */
public class IgnoredClassRunner extends Runner {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Class f99330a;

    @Override // org.junit.runner.Runner, org.junit.runner.Describable
    public Description getDescription() {
        return Description.f(this.f99330a);
    }

    @Override // org.junit.runner.Runner
    public void run(RunNotifier r3) {
        r3.h(getDescription());
    }
}
