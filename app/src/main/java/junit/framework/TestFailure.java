package junit.framework;

/* JADX INFO: loaded from: classes7.dex */
public class TestFailure {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected Test f86050a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected Throwable f86051b;

    public TestFailure(Test r3, Throwable r4) {
        this.f86050a = r3;
        this.f86051b = r4;
    }

    public String toString() {
        return this.f86050a + ": " + this.f86051b.getMessage();
    }
}
