package ads_mobile_sdk;

import com.google.android.libraries.ads.mobile.sdk.common.LoadAdError;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: loaded from: classes.dex */
public final enum jn1 extends Enum {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final jn1 f7976a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final jn1 f7977b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final jn1 f7978c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final jn1 f7979d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final jn1 f7980e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final jn1 f7981f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final jn1 f7982g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final jn1 f7983h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final jn1 f7984i = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final jn1 f7985j = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final jn1 f7986k = null;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final jn1 f7987l = null;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final jn1 f7988m = null;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final jn1 f7989n = null;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final jn1 f7990o = null;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final /* synthetic */ jn1[] f7991p = null;

    static {
        jn1 r3 = new jn1("INTERNAL_ERROR", 0);
        f7976a = r3;
        jn1 r4 = new jn1("INVALID_REQUEST", 1);
        f7977b = r4;
        jn1 r5 = new jn1("NO_FILL", 2);
        f7978c = r5;
        jn1 r6 = new jn1("APP_ID_MISSING", 3);
        f7979d = r6;
        jn1 r7 = new jn1("NETWORK_ERROR", 4);
        f7980e = r7;
        jn1 r8 = new jn1("INVALID_AD_UNIT_ID", 5);
        jn1 r9 = new jn1("INVALID_AD_SIZE", 6);
        jn1 r10 = new jn1("MEDIATION_SHOW_ERROR", 7);
        jn1 r11 = new jn1("NOT_READY", 8);
        jn1 r12 = new jn1("AD_RESPONSE_ALREADY_USED", 9);
        f7981f = r12;
        jn1 r13 = new jn1("APP_NOT_FOREGROUND", 10);
        f7982g = r13;
        jn1 r14 = new jn1("INTERNAL_SHOW_ERROR", 11);
        jn1 r15 = new jn1("MEDIATION_NO_FILL", 12);
        f7983h = r15;
        jn1 r16 = new jn1("INVALID_AD_RESPONSE", 13);
        f7984i = r16;
        jn1 r17 = new jn1("REQUEST_ID_MISMATCH", 14);
        f7985j = r17;
        jn1 r18 = new jn1("TIMEOUT", 15);
        f7986k = r18;
        jn1 r19 = new jn1("CANCELLED", 16);
        f7987l = r19;
        jn1 r20 = new jn1("WEB_VIEW_DESTROYED_ERROR", 17);
        f7988m = r20;
        jn1 r21 = new jn1("ADAPTER_INITIALIZATION_ERROR", 18);
        f7989n = r21;
        jn1 r22 = new jn1("INVALID_DATA_URL", 19);
        f7990o = r22;
        jn1[] r23 = {r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22};
        f7991p = r23;
        EnumEntriesKt.a(r23);
    }

    public jn1(String r3, int r4) {
        super(r3, r4);
    }

    public static jn1[] values() {
        return (jn1[]) f7991p.clone();
    }

    public final LoadAdError.ErrorCode d() {
        switch(ordinal()) {
            case 0: goto L45;
            case 1: goto L43;
            case 2: goto L41;
            case 3: goto L39;
            case 4: goto L37;
            case 5: goto L35;
            case 6: goto L33;
            case 7: goto L31;
            case 8: goto L29;
            case 9: goto L27;
            case 10: goto L25;
            case 11: goto L23;
            case 12: goto L21;
            case 13: goto L19;
            case 14: goto L17;
            case 15: goto L15;
            case 16: goto L13;
            case 17: goto L11;
            case 18: goto L9;
            case 19: goto L7;
            default: goto L5;
        };
    L5:
        throw new NoWhenBranchMatchedException();
    L7:
        return LoadAdError.ErrorCode.f33713b;
    L9:
        return LoadAdError.ErrorCode.f33713b;
    L11:
        return LoadAdError.ErrorCode.f33713b;
    L13:
        return LoadAdError.ErrorCode.f33718g;
    L15:
        return LoadAdError.ErrorCode.f33717f;
    L17:
        return LoadAdError.ErrorCode.f33721j;
    L19:
        return LoadAdError.ErrorCode.f33722k;
    L21:
        return LoadAdError.ErrorCode.f33716e;
    L23:
        return LoadAdError.ErrorCode.f33713b;
    L25:
        return LoadAdError.ErrorCode.f33713b;
    L27:
        return LoadAdError.ErrorCode.f33723l;
    L29:
        return LoadAdError.ErrorCode.f33713b;
    L31:
        return LoadAdError.ErrorCode.f33713b;
    L33:
        return LoadAdError.ErrorCode.f33714c;
    L35:
        return LoadAdError.ErrorCode.f33714c;
    L37:
        return LoadAdError.ErrorCode.f33715d;
    L39:
        return LoadAdError.ErrorCode.f33720i;
    L41:
        return LoadAdError.ErrorCode.f33716e;
    L43:
        return LoadAdError.ErrorCode.f33714c;
    L45:
        return LoadAdError.ErrorCode.f33713b;
    }
}
