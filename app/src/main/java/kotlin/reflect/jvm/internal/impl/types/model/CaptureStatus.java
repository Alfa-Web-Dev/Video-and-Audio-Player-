package kotlin.reflect.jvm.internal.impl.types.model;

/* JADX INFO: loaded from: classes7.dex */
public final enum CaptureStatus extends Enum<CaptureStatus> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final CaptureStatus f90522a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final CaptureStatus f90523b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final CaptureStatus f90524c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final /* synthetic */ CaptureStatus[] f90525d = null;

    static {
        f90522a = new CaptureStatus("FOR_SUBTYPING", 0);
        f90523b = new CaptureStatus("FOR_INCORPORATION", 1);
        f90524c = new CaptureStatus("FROM_EXPRESSION", 2);
        f90525d = d();
    }

    private CaptureStatus(String r3, int r4) {
        super(r3, r4);
    }

    private static final /* synthetic */ CaptureStatus[] d() {
        return new CaptureStatus[]{f90522a, f90523b, f90524c};
    }

    public static CaptureStatus valueOf(String r3) {
        return (CaptureStatus) Enum.valueOf(CaptureStatus.class, r3);
    }

    public static CaptureStatus[] values() {
        return (CaptureStatus[]) f90525d.clone();
    }
}
