package ads_mobile_sdk;

import com.google.android.libraries.ads.mobile.sdk.common.AdChoicesInfo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public abstract class tm1 {
    public static final AdChoicesInfo a(sm1 r3) {
        Intrinsics.h(r3, "<this>");
        String r4 = r3.f14610a;
        List r5 = r3.f14611b;
        ArrayList r6 = new ArrayList(CollectionsKt.y(r5, 10));
        Iterator r7 = r5.iterator();
    L4:
        if (r7.hasNext() == false) goto L7;
        r6.add(((lp1) r7.next()).a());
        goto L4
    L7:
        return new AdChoicesInfo(r4, r6);
    }
}
