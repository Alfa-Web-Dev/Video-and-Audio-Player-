package kotlin.reflect.jvm.internal.impl.types.error;

/* JADX INFO: loaded from: classes7.dex */
public final enum ErrorEntity extends Enum<ErrorEntity> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final ErrorEntity f90421b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final ErrorEntity f90422c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final ErrorEntity f90423d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final ErrorEntity f90424e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final ErrorEntity f90425f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final ErrorEntity f90426g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final ErrorEntity f90427h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final /* synthetic */ ErrorEntity[] f90428i = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f90429a;

    static {
        f90421b = new ErrorEntity("ERROR_CLASS", 0, "<Error class: %s>");
        f90422c = new ErrorEntity("ERROR_FUNCTION", 1, "<Error function>");
        f90423d = new ErrorEntity("ERROR_SCOPE", 2, "<Error scope>");
        f90424e = new ErrorEntity("ERROR_MODULE", 3, "<Error module>");
        f90425f = new ErrorEntity("ERROR_PROPERTY", 4, "<Error property>");
        f90426g = new ErrorEntity("ERROR_TYPE", 5, "[Error type: %s]");
        f90427h = new ErrorEntity("PARENT_OF_ERROR_SCOPE", 6, "<Fake parent for error lexical scope>");
        f90428i = d();
    }

    private ErrorEntity(String r3, int r4, String r5) {
        super(r3, r4);
        this.f90429a = r5;
    }

    private static final /* synthetic */ ErrorEntity[] d() {
        return new ErrorEntity[]{f90421b, f90422c, f90423d, f90424e, f90425f, f90426g, f90427h};
    }

    public static ErrorEntity valueOf(String r3) {
        return (ErrorEntity) Enum.valueOf(ErrorEntity.class, r3);
    }

    public static ErrorEntity[] values() {
        return (ErrorEntity[]) f90428i.clone();
    }

    public final String h() {
        return this.f90429a;
    }
}
