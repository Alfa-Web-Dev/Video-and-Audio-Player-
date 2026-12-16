package ads_mobile_sdk;

import android.content.ComponentName;
import android.content.Intent;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.text.Regex;

/* JADX INFO: loaded from: classes.dex */
public final class cw extends Lambda implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Intent f2334a;

    public cw(Intent r3) {
        this.f2334a = r3;
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object r5) {
        String r6 = (String) r5;
        Intrinsics.h(r6, "it");
        String[] r7 = (String[]) new Regex("/").o(r6, 2).toArray(new String[0]);
        if (r7.length != 2) goto L6;
        this.f2334a.setComponent(new ComponentName(r7[0], r7[1]));
    L6:
        return Unit.f86163a;
    }
}
