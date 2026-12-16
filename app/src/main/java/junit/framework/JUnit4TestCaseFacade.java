package junit.framework;

import org.junit.runner.Describable;
import org.junit.runner.Description;

/* JADX INFO: loaded from: classes7.dex */
public class JUnit4TestCaseFacade implements Test, Describable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Description f86048a;

    JUnit4TestCaseFacade(Description r3) {
        this.f86048a = r3;
    }

    @Override // junit.framework.Test
    public void a(TestResult r3) {
        throw new RuntimeException("This test stub created only for informational purposes.");
    }

    @Override // junit.framework.Test
    public int b() {
        return 1;
    }

    @Override // org.junit.runner.Describable
    public Description getDescription() {
        return this.f86048a;
    }

    public String toString() {
        return getDescription().toString();
    }
}
