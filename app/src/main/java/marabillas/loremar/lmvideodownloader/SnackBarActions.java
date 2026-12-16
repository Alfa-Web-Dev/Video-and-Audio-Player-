package marabillas.loremar.lmvideodownloader;

/* JADX INFO: loaded from: classes7.dex */
public final enum SnackBarActions extends Enum<SnackBarActions> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final SnackBarActions f93931a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final SnackBarActions f93932b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final SnackBarActions f93933c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final /* synthetic */ SnackBarActions[] f93934d = null;

    static {
        f93931a = new SnackBarActions("FB_DOWNLOAD_NOTIFY", 0);
        f93932b = new SnackBarActions("FB_DWN_INSTRUCTION", 1);
        f93933c = new SnackBarActions("INSTA_DWN_INST", 2);
        f93934d = d();
    }

    private SnackBarActions(String r3, int r4) {
        super(r3, r4);
    }

    private static /* synthetic */ SnackBarActions[] d() {
        return new SnackBarActions[]{f93931a, f93932b, f93933c};
    }

    public static SnackBarActions valueOf(String r3) {
        return (SnackBarActions) Enum.valueOf(SnackBarActions.class, r3);
    }

    public static SnackBarActions[] values() {
        return (SnackBarActions[]) f93934d.clone();
    }
}
