package ads_mobile_sdk;

import com.google.android.gms.cast.MediaError;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: loaded from: classes.dex */
public final enum au0 extends Enum {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final zt0 f723b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final au0 f724c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final au0 f725d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final au0 f726e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final au0 f727f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final au0 f728g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final au0 f729h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final au0 f730i = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final au0 f731j = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final au0 f732k = null;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final /* synthetic */ au0[] f733l = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f734a;

    static {
        au0 r3 = new au0("FILL", 0, 0);
        f724c = r3;
        au0 r4 = new au0("NO_FILL", 1, 1);
        f725d = r4;
        au0 r5 = new au0("TIMEOUT", 2, 2);
        f726e = r5;
        au0 r6 = new au0("NOT_FOUND", 3, 3);
        f727f = r6;
        au0 r7 = new au0("CANCELLED", 4, 4);
        f728g = r7;
        au0 r8 = new au0("EXCEPTION", 5, 5);
        f729h = r8;
        au0 r9 = new au0(MediaError.ERROR_TYPE_ERROR, 6, 6);
        f730i = r9;
        au0 r10 = new au0("RENDERED_BUT_LOST", 7, 8);
        f731j = r10;
        au0 r11 = new au0("INFLIGHT", 8, 9);
        f732k = r11;
        au0[] r12 = {r3, r4, r5, r6, r7, r8, r9, r10, r11};
        f733l = r12;
        EnumEntriesKt.a(r12);
        f723b = new zt0();
    }

    public au0(String r3, int r4, int r5) {
        super(r3, r4);
        this.f734a = r5;
    }

    public static au0[] values() {
        return (au0[]) f733l.clone();
    }

    public final int d() {
        return this.f734a;
    }
}
