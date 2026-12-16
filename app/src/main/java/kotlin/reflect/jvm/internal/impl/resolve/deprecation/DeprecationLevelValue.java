package kotlin.reflect.jvm.internal.impl.resolve.deprecation;

import com.google.android.gms.cast.MediaError;

/* JADX INFO: loaded from: classes7.dex */
public final enum DeprecationLevelValue extends Enum<DeprecationLevelValue> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final DeprecationLevelValue f89750a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final DeprecationLevelValue f89751b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final DeprecationLevelValue f89752c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final /* synthetic */ DeprecationLevelValue[] f89753d = null;

    static {
        f89750a = new DeprecationLevelValue("WARNING", 0);
        f89751b = new DeprecationLevelValue(MediaError.ERROR_TYPE_ERROR, 1);
        f89752c = new DeprecationLevelValue("HIDDEN", 2);
        f89753d = d();
    }

    private DeprecationLevelValue(String r3, int r4) {
        super(r3, r4);
    }

    private static final /* synthetic */ DeprecationLevelValue[] d() {
        return new DeprecationLevelValue[]{f89750a, f89751b, f89752c};
    }

    public static DeprecationLevelValue valueOf(String r3) {
        return (DeprecationLevelValue) Enum.valueOf(DeprecationLevelValue.class, r3);
    }

    public static DeprecationLevelValue[] values() {
        return (DeprecationLevelValue[]) f89753d.clone();
    }
}
