package com.mbridge.msdk.dycreator.listener.action;

/* JADX INFO: loaded from: classes5.dex */
public final enum EAction extends Enum<EAction> {
    public static final EAction ACTIVITY = null;
    public static final EAction CLOSE = null;
    public static final EAction DEEPLINK = null;
    public static final EAction DOWNLOAD = null;
    public static final EAction FEEDBACK = null;
    public static final EAction INSTALL = null;
    public static final EAction NOTICE = null;
    public static final EAction PERMISSION_INFO = null;
    public static final EAction PRIVATE_ADDRESS = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final /* synthetic */ EAction[] f53313a = null;

    static {
        DOWNLOAD = new EAction("DOWNLOAD", 0);
        DEEPLINK = new EAction("DEEPLINK", 1);
        INSTALL = new EAction("INSTALL", 2);
        CLOSE = new EAction("CLOSE", 3);
        ACTIVITY = new EAction("ACTIVITY", 4);
        FEEDBACK = new EAction("FEEDBACK", 5);
        NOTICE = new EAction("NOTICE", 6);
        PERMISSION_INFO = new EAction("PERMISSION_INFO", 7);
        PRIVATE_ADDRESS = new EAction("PRIVATE_ADDRESS", 8);
        f53313a = d();
    }

    private EAction(String r3, int r4) {
        super(r3, r4);
    }

    private static /* synthetic */ EAction[] d() {
        return new EAction[]{DOWNLOAD, DEEPLINK, INSTALL, CLOSE, ACTIVITY, FEEDBACK, NOTICE, PERMISSION_INFO, PRIVATE_ADDRESS};
    }

    public static EAction valueOf(String r3) {
        return (EAction) Enum.valueOf(EAction.class, r3);
    }

    public static EAction[] values() {
        return (EAction[]) f53313a.clone();
    }
}
