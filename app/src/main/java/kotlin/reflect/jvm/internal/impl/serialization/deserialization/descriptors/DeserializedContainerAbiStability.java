package kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors;

/* JADX INFO: loaded from: classes7.dex */
public final enum DeserializedContainerAbiStability extends Enum<DeserializedContainerAbiStability> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final DeserializedContainerAbiStability f90087a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final DeserializedContainerAbiStability f90088b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final DeserializedContainerAbiStability f90089c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final /* synthetic */ DeserializedContainerAbiStability[] f90090d = null;

    static {
        f90087a = new DeserializedContainerAbiStability("STABLE", 0);
        f90088b = new DeserializedContainerAbiStability("FIR_UNSTABLE", 1);
        f90089c = new DeserializedContainerAbiStability("IR_UNSTABLE", 2);
        f90090d = d();
    }

    private DeserializedContainerAbiStability(String r3, int r4) {
        super(r3, r4);
    }

    private static final /* synthetic */ DeserializedContainerAbiStability[] d() {
        return new DeserializedContainerAbiStability[]{f90087a, f90088b, f90089c};
    }

    public static DeserializedContainerAbiStability valueOf(String r3) {
        return (DeserializedContainerAbiStability) Enum.valueOf(DeserializedContainerAbiStability.class, r3);
    }

    public static DeserializedContainerAbiStability[] values() {
        return (DeserializedContainerAbiStability[]) f90090d.clone();
    }
}
