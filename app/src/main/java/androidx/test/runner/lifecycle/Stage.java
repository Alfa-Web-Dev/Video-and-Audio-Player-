package androidx.test.runner.lifecycle;

/* JADX INFO: loaded from: classes2.dex */
public final enum Stage extends Enum<Stage> {
    private static final /* synthetic */ Stage[] $VALUES = null;
    public static final Stage CREATED = null;
    public static final Stage DESTROYED = null;
    public static final Stage PAUSED = null;
    public static final Stage PRE_ON_CREATE = null;
    public static final Stage RESTARTED = null;
    public static final Stage RESUMED = null;
    public static final Stage STARTED = null;
    public static final Stage STOPPED = null;

    static {
        Stage r3 = new Stage("PRE_ON_CREATE", 0);
        PRE_ON_CREATE = r3;
        Stage r4 = new Stage("CREATED", 1);
        CREATED = r4;
        Stage r5 = new Stage("STARTED", 2);
        STARTED = r5;
        Stage r6 = new Stage("RESUMED", 3);
        RESUMED = r6;
        Stage r7 = new Stage("PAUSED", 4);
        PAUSED = r7;
        Stage r8 = new Stage("STOPPED", 5);
        STOPPED = r8;
        Stage r9 = new Stage("RESTARTED", 6);
        RESTARTED = r9;
        Stage r10 = new Stage("DESTROYED", 7);
        DESTROYED = r10;
        $VALUES = new Stage[]{r3, r4, r5, r6, r7, r8, r9, r10};
    }

    private Stage(String r3, int r4) {
        super(r3, r4);
    }

    public static Stage valueOf(String r3) {
        return (Stage) Enum.valueOf(Stage.class, r3);
    }

    public static Stage[] values() {
        return (Stage[]) $VALUES.clone();
    }
}
