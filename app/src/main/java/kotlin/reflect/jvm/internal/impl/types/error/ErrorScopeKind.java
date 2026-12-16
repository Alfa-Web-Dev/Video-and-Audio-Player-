package kotlin.reflect.jvm.internal.impl.types.error;

/* JADX INFO: loaded from: classes7.dex */
public final enum ErrorScopeKind extends Enum<ErrorScopeKind> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final ErrorScopeKind f90440b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final ErrorScopeKind f90441c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final ErrorScopeKind f90442d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final ErrorScopeKind f90443e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final ErrorScopeKind f90444f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final ErrorScopeKind f90445g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final ErrorScopeKind f90446h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final ErrorScopeKind f90447i = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final ErrorScopeKind f90448j = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final ErrorScopeKind f90449k = null;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final /* synthetic */ ErrorScopeKind[] f90450l = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f90451a;

    static {
        f90440b = new ErrorScopeKind("CAPTURED_TYPE_SCOPE", 0, "No member resolution should be done on captured type, it used only during constraint system resolution");
        f90441c = new ErrorScopeKind("INTEGER_LITERAL_TYPE_SCOPE", 1, "Scope for integer literal type (%s)");
        f90442d = new ErrorScopeKind("ERASED_RECEIVER_TYPE_SCOPE", 2, "Error scope for erased receiver type");
        f90443e = new ErrorScopeKind("SCOPE_FOR_ABBREVIATION_TYPE", 3, "Scope for abbreviation %s");
        f90444f = new ErrorScopeKind("STUB_TYPE_SCOPE", 4, "Scope for stub type %s");
        f90445g = new ErrorScopeKind("NON_CLASSIFIER_SUPER_TYPE_SCOPE", 5, "A scope for common supertype which is not a normal classifier");
        f90446h = new ErrorScopeKind("ERROR_TYPE_SCOPE", 6, "Scope for error type %s");
        f90447i = new ErrorScopeKind("UNSUPPORTED_TYPE_SCOPE", 7, "Scope for unsupported type %s");
        f90448j = new ErrorScopeKind("SCOPE_FOR_ERROR_CLASS", 8, "Error scope for class %s with arguments: %s");
        f90449k = new ErrorScopeKind("SCOPE_FOR_ERROR_RESOLUTION_CANDIDATE", 9, "Error resolution candidate for call %s");
        f90450l = d();
    }

    private ErrorScopeKind(String r3, int r4, String r5) {
        super(r3, r4);
        this.f90451a = r5;
    }

    private static final /* synthetic */ ErrorScopeKind[] d() {
        return new ErrorScopeKind[]{f90440b, f90441c, f90442d, f90443e, f90444f, f90445g, f90446h, f90447i, f90448j, f90449k};
    }

    public static ErrorScopeKind valueOf(String r3) {
        return (ErrorScopeKind) Enum.valueOf(ErrorScopeKind.class, r3);
    }

    public static ErrorScopeKind[] values() {
        return (ErrorScopeKind[]) f90450l.clone();
    }

    public final String h() {
        return this.f90451a;
    }
}
