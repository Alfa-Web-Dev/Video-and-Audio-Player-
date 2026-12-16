package ads_mobile_sdk;

import com.rareprob.adsengine.ListAdTypeShortCode;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: loaded from: classes.dex */
public final enum u extends Enum {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final u f15728b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final u f15729c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final u f15730d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final u f15731e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final u f15732f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final u f15733g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final u f15734h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ u[] f15735i = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f15736a;

    static {
        u r3 = new u(ListAdTypeShortCode.NONE, 0, -2);
        f15728b = r3;
        u r4 = new u("STOPPED", 1, -1);
        f15729c = r4;
        u r5 = new u("PAUSED", 2, 0);
        f15730d = r5;
        u r6 = new u("CREATED", 3, 1);
        f15731e = r6;
        u r7 = new u("INITIAL", 4, 2);
        f15732f = r7;
        u r8 = new u("STARTED", 5, 3);
        f15733g = r8;
        u r9 = new u("RESUMED", 6, 4);
        f15734h = r9;
        u[] r10 = {r3, r4, r5, r6, r7, r8, r9};
        f15735i = r10;
        EnumEntriesKt.a(r10);
    }

    public u(String r3, int r4, int r5) {
        super(r3, r4);
        this.f15736a = r5;
    }

    public static u[] values() {
        return (u[]) f15735i.clone();
    }
}
