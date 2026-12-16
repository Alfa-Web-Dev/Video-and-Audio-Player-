package org.junit.runner;

import org.junit.runner.notification.RunNotifier;

/* JADX INFO: loaded from: classes3.dex */
public abstract class Runner implements Describable {
    public Runner() {
    }

    @Override // org.junit.runner.Describable
    public abstract Description getDescription();

    public abstract void run(RunNotifier r3);

    public int testCount() {
        return getDescription().x();
    }
}
