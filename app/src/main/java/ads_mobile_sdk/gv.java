package ads_mobile_sdk;

import com.rareprob.adsengine.ListAdTypeShortCode;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: loaded from: classes.dex */
public final enum gv extends Enum {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final gv f5807a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final gv f5808b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final gv f5809c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ gv[] f5810d = null;

    static {
        gv r3 = new gv("INLINE", 0);
        f5807a = r3;
        gv r4 = new gv("RECURSIVE", 1);
        f5808b = r4;
        gv r5 = new gv(ListAdTypeShortCode.NONE, 2);
        f5809c = r5;
        gv[] r6 = {r3, r4, r5};
        f5810d = r6;
        EnumEntriesKt.a(r6);
    }

    public gv(String r3, int r4) {
        super(r3, r4);
    }

    public static gv[] values() {
        return (gv[]) f5810d.clone();
    }
}
