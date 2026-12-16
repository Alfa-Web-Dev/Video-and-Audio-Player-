package org.junit.runners;

import java.lang.annotation.ElementType;
import java.lang.annotation.Inherited;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import org.junit.internal.AssumptionViolatedException;
import org.junit.runner.Description;
import org.junit.runner.Runner;
import org.junit.runner.notification.Failure;
import org.junit.runner.notification.RunNotifier;
import org.junit.runners.parameterized.BlockJUnit4ClassRunnerWithParametersFactory;
import org.junit.runners.parameterized.ParametersRunnerFactory;

/* JADX INFO: loaded from: classes4.dex */
public class Parameterized extends Suite {

    /* JADX INFO: renamed from: org.junit.runners.Parameterized$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    @Target({ElementType.METHOD})
    @Retention(RetentionPolicy.RUNTIME)
    public @interface AfterParam {
    }

    private static class AssumptionViolationRunner extends Runner {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Description f99503a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final AssumptionViolatedException f99504b;

        @Override // org.junit.runner.Runner, org.junit.runner.Describable
        public Description getDescription() {
            return this.f99503a;
        }

        @Override // org.junit.runner.Runner
        public void run(RunNotifier r4) {
            r4.d(new Failure(this.f99503a, this.f99504b));
        }
    }

    @Target({ElementType.METHOD})
    @Retention(RetentionPolicy.RUNTIME)
    public @interface BeforeParam {
    }

    @Target({ElementType.FIELD})
    @Retention(RetentionPolicy.RUNTIME)
    public @interface Parameter {
        int value() default 0;
    }

    /* JADX WARN: Method from annotation default annotation not found: name */
    @Target({ElementType.METHOD})
    @Retention(RetentionPolicy.RUNTIME)
    public @interface Parameters {
    }

    private static class RunnersFactory {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final ParametersRunnerFactory f99505a = null;

        static {
            f99505a = new BlockJUnit4ClassRunnerWithParametersFactory();
        }
    }

    /* JADX WARN: Method from annotation default annotation not found: value */
    @Target({ElementType.TYPE})
    @Inherited
    @Retention(RetentionPolicy.RUNTIME)
    public @interface UseParametersRunnerFactory {
    }
}
