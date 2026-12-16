package com.vungle.ads.internal;

import android.graphics.Bitmap;
import android.widget.ImageView;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes6.dex */
public final class f1 extends Lambda implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ImageView f80579a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Bitmap f80580b;

    public f1(ImageView r3, Bitmap r4) {
        this.f80579a = r3;
        this.f80580b = r4;
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        this.f80579a.setImageBitmap(this.f80580b);
        return Unit.f86163a;
    }
}
