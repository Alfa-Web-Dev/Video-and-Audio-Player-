package ads_mobile_sdk;

import com.google.android.gms.cast.MediaError;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: loaded from: classes.dex */
public final enum ft1 extends Enum {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ft1 f5022a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final ft1 f5023b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final ft1 f5024c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final ft1 f5025d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ ft1[] f5026e = null;

    static {
        ft1 r3 = new ft1("DEBUG", 0);
        f5022a = r3;
        ft1 r4 = new ft1("INFO", 1);
        f5023b = r4;
        ft1 r5 = new ft1("WARNING", 2);
        f5024c = r5;
        ft1 r6 = new ft1(MediaError.ERROR_TYPE_ERROR, 3);
        f5025d = r6;
        ft1[] r7 = {r3, r4, r5, r6};
        f5026e = r7;
        EnumEntriesKt.a(r7);
    }

    public ft1(String r3, int r4) {
        super(r3, r4);
    }

    public static ft1[] values() {
        return (ft1[]) f5026e.clone();
    }
}
