package ads_mobile_sdk;

import com.google.common.collect.ImmutableList;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class lf4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final cf4 f9386a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ImmutableList f9387b;

    public lf4(cf4 r4, long... r5) {
        this.f9386a = r4;
        ArrayList r6 = new ArrayList();
        int r3 = 0;
    L4:
        if (r3 >= r5.length) goto L6;
        r6.add(Long.valueOf(r5[r3]));
        r3 = r3 + 1;
        goto L4
    L6:
        this.f9387b = ImmutableList.y(r6);
    }
}
