package androidx.test.runner.lifecycle;

/* JADX INFO: loaded from: classes2.dex */
public final enum ApplicationStage extends Enum<ApplicationStage> {
    private static final /* synthetic */ ApplicationStage[] $VALUES = null;
    public static final ApplicationStage CREATED = null;
    public static final ApplicationStage PRE_ON_CREATE = null;

    static {
        ApplicationStage r3 = new ApplicationStage("PRE_ON_CREATE", 0);
        PRE_ON_CREATE = r3;
        ApplicationStage r4 = new ApplicationStage("CREATED", 1);
        CREATED = r4;
        $VALUES = new ApplicationStage[]{r3, r4};
    }

    private ApplicationStage(String r3, int r4) {
        super(r3, r4);
    }

    public static ApplicationStage valueOf(String r3) {
        return (ApplicationStage) Enum.valueOf(ApplicationStage.class, r3);
    }

    public static ApplicationStage[] values() {
        return (ApplicationStage[]) $VALUES.clone();
    }
}
