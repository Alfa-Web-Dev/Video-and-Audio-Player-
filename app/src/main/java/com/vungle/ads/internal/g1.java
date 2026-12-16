package com.vungle.ads.internal;

import android.graphics.Bitmap;
import android.os.Handler;
import android.widget.ImageView;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes6.dex */
public final class g1 extends Lambda implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ImageView f80583a;

    public g1(ImageView r3) {
        this.f80583a = r3;
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object r3) {
        Bitmap r4 = (Bitmap) r3;
        Intrinsics.h(r4, "it");
        ImageView r5 = this.f80583a;
        if (r5 == null) goto L6;
        Handler r6 = com.vungle.ads.internal.util.z.f81492a;
        com.vungle.ads.internal.util.z.a(new f1(r5, r4));
    L6:
        return Unit.f86163a;
    }
}
