package junit.framework;

/* JADX INFO: loaded from: classes7.dex */
public class AssertionFailedError extends AssertionError {
    private static final long serialVersionUID = 1;

    public AssertionFailedError() {
    }

    private static String a(String r3) {
        if (r3 != null) goto L5;
        return "";
    L5:
        return r3;
    }

    public AssertionFailedError(String r3) {
        super(a(r3));
    }
}
