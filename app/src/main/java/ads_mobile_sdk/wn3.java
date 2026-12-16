package ads_mobile_sdk;

import kotlin.enums.EnumEntriesKt;

/* JADX INFO: loaded from: classes.dex */
public final enum wn3 extends Enum {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final wn3 f17797a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final wn3 f17798b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ wn3[] f17799c = null;

    static {
        wn3 r3 = new wn3("SEQUENTIAL", 0);
        f17797a = r3;
        wn3 r4 = new wn3("ASYNC", 1);
        f17798b = r4;
        wn3[] r5 = {r3, r4};
        f17799c = r5;
        EnumEntriesKt.a(r5);
    }

    public wn3(String r3, int r4) {
        super(r3, r4);
    }

    public static wn3[] values() {
        return (wn3[]) f17799c.clone();
    }
}
