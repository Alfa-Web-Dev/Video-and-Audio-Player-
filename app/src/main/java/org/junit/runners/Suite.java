package org.junit.runners;

import java.lang.annotation.ElementType;
import java.lang.annotation.Inherited;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.List;
import org.junit.runner.Description;
import org.junit.runner.Runner;
import org.junit.runner.notification.RunNotifier;

/* JADX INFO: loaded from: classes4.dex */
public class Suite extends ParentRunner<Runner> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final List f99529f;

    @Target({ElementType.TYPE})
    @Inherited
    @Retention(RetentionPolicy.RUNTIME)
    public @interface SuiteClasses {
    }

    protected Description B(Runner r3) {
        return r3.getDescription();
    }

    protected void C(Runner r3, RunNotifier r4) {
        r3.run(r4);
    }

    @Override // org.junit.runners.ParentRunner
    protected /* bridge */ /* synthetic */ Description i(Object r3) {
        return B((Runner) r3);
    }

    @Override // org.junit.runners.ParentRunner
    protected List j() {
        return this.f99529f;
    }

    @Override // org.junit.runners.ParentRunner
    protected /* bridge */ /* synthetic */ void p(Object r3, RunNotifier r4) {
        C((Runner) r3, r4);
    }
}
