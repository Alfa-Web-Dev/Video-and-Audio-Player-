package ads_mobile_sdk;

import java.util.Map;
import kotlin.reflect.KProperty;

/* JADX INFO: loaded from: classes.dex */
public final class ic1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ KProperty[] f6957b = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ay3 f6958a;

    static {
        f6957b = new KProperty[]{fl.a(ic1.class, "impressionData", "getImpressionData()Ljava/util/Map;", 0)};
    }

    public ic1() {
        this.f6958a = new ay3(null);
    }

    public final String a() {
        ay3 r3 = this.f6958a;
        KProperty[] r4 = f6957b;
        Map r5 = (Map) r3.getValue(this, r4[0]);
        if (r5 == null) goto L5;
        Object r6 = r5.get("targetAppId");
    L7:
        if ((r6 instanceof String) == false) goto L9;
        String r7 = (String) r6;
    L10:
        if (r7 != null) goto L20;
        Map r8 = (Map) this.f6958a.getValue(this, r4[0]);
        if (r8 == null) goto L14;
        Object r9 = r8.get("targetPackageName");
    L16:
        if ((r9 instanceof String) == true) goto L18;
        return null;
    L18:
        return (String) r9;
    L14:
        r9 = null;
        goto L16
    L20:
        return r7;
    L9:
        r7 = null;
        goto L10
    L5:
        r6 = null;
        goto L7
    }
}
