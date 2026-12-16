package ads_mobile_sdk;

import kotlin.enums.EnumEntriesKt;

/* JADX INFO: loaded from: classes.dex */
public final enum w61 extends Enum {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final w61 f17414b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final w61 f17415c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final w61 f17416d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final w61 f17417e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ w61[] f17418f = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f17419a;

    static {
        w61 r3 = new w61("UNKNOWN", 0, 0);
        f17414b = r3;
        w61 r4 = new w61("PLAYING", 1, 1);
        f17415c = r4;
        w61 r5 = new w61("PAUSED", 2, 2);
        f17416d = r5;
        w61 r6 = new w61("ENDED", 3, 3);
        f17417e = r6;
        w61[] r7 = {r3, r4, r5, r6, new w61("READY", 4, 5)};
        f17418f = r7;
        EnumEntriesKt.a(r7);
    }

    public w61(String r3, int r4, int r5) {
        super(r3, r4);
        this.f17419a = r5;
    }

    public static w61[] values() {
        return (w61[]) f17418f.clone();
    }
}
