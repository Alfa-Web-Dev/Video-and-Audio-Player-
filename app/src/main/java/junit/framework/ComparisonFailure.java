package junit.framework;

/* JADX INFO: loaded from: classes7.dex */
public class ComparisonFailure extends AssertionFailedError {
    private static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f86040a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f86041b;

    @Override // java.lang.Throwable
    public String getMessage() {
        return new ComparisonCompactor(20, this.f86040a, this.f86041b).b(super.getMessage());
    }
}
