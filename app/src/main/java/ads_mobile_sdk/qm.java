package ads_mobile_sdk;

import android.content.Context;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class qm extends wv3 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Context f13143d;

    public qm(Context r3) {
        Intrinsics.h(r3, "context");
        super(w31.f17340t);
        this.f13143d = r3;
    }

    @Override // ads_mobile_sdk.xp3
    public final d41 f() {
        return d41.f2506n;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v3, types: [java.util.ArrayList] */
    @Override // ads_mobile_sdk.xp3
    public final Object u(Continuation r8) {
        r41 r3 = t41.f15105f;
        Context r4 = this.f13143d;
        Intrinsics.h(r4, "<this>");
        String[] r5 = r4.getPackageManager().getPackageInfo(r4.getPackageName(), 4096).requestedPermissions;
        if (r5 == null) goto L12;
        List r6 = ArraysKt.q1(r5);
        if (r6 == null) goto L12;
        ?? r7 = new ArrayList();
        Iterator r9 = r6.iterator();
    L8:
        if (r9.hasNext() == false) goto L14;
        Object r10 = r9.next();
        String r11 = (String) r10;
        r41 r12 = t41.f15105f;
        Intrinsics.e(r11);
        if (r41.i(r4, r11) == false) goto L8;
        r7.add(r10);
    L14:
        return new u21(new pm(r7));
    L12:
        r7 = CollectionsKt.n();
        goto L14
    }
}
