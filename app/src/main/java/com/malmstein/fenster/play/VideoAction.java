package com.malmstein.fenster.play;

/* JADX INFO: loaded from: classes5.dex */
public final enum VideoAction extends Enum<VideoAction> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final VideoAction f50968a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final VideoAction f50969b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final VideoAction f50970c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final VideoAction f50971d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final VideoAction f50972e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final VideoAction f50973f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final VideoAction f50974g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final /* synthetic */ VideoAction[] f50975h = null;

    static {
        f50968a = new VideoAction("LOCK_VIDEO", 0);
        f50969b = new VideoAction("PLAY_IN_BACKGROUND", 1);
        f50970c = new VideoAction("PLAY", 2);
        f50971d = new VideoAction("FETCHDATA", 3);
        f50972e = new VideoAction("DELETE", 4);
        f50973f = new VideoAction("FILTER_DUPLICATE", 5);
        f50974g = new VideoAction("SHARE", 6);
        f50975h = d();
    }

    private VideoAction(String r3, int r4) {
        super(r3, r4);
    }

    private static /* synthetic */ VideoAction[] d() {
        return new VideoAction[]{f50968a, f50969b, f50970c, f50971d, f50972e, f50973f, f50974g};
    }

    public static VideoAction valueOf(String r3) {
        return (VideoAction) Enum.valueOf(VideoAction.class, r3);
    }

    public static VideoAction[] values() {
        return (VideoAction[]) f50975h.clone();
    }
}
